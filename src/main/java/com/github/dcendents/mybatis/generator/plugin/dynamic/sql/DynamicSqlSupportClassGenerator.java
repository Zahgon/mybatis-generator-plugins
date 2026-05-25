/**
 *    Copyright 2006-2018 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package com.github.dcendents.mybatis.generator.plugin.dynamic.sql;

import static org.mybatis.generator.codegen.mybatis3.MyBatis3FormattingUtilities.getEscapedColumnName;
import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.lang3.StringUtils;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.internal.util.JavaBeansUtil;
import org.mybatis.generator.internal.util.StringUtility;

public class DynamicSqlSupportClassGenerator {

    private IntrospectedTable introspectedTable;

    private CommentGenerator commentGenerator;

    private String sqlTableClassName;

    private boolean addAliasedColumns;

    private boolean addTableAlias;

    private String tableAliasFieldName;

    private Properties properties;

    private DynamicSqlSupportClassGenerator() {
        super();
    }

    public TopLevelClass generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateClassName() {
        FullyQualifiedJavaType mapperType = new FullyQualifiedJavaType(introspectedTable.getMyBatis3JavaMapperType());
        FullyQualifiedJavaType recordType = new FullyQualifiedJavaType(introspectedTable.getBaseRecordType());
        //$NON-NLS-1$ //$NON-NLS-2$
        return mapperType.getPackageName() + "." + recordType.getShortNameWithoutTypeArguments() + "DynamicSqlSupport";
    }

    private TopLevelClass buildBasicClass() {
        TopLevelClass topLevelClass = new TopLevelClass(calculateClassName());
        topLevelClass.setVisibility(JavaVisibility.PUBLIC);
        topLevelClass.setFinal(true);
        //$NON-NLS-1$
        topLevelClass.addImportedType(new FullyQualifiedJavaType("org.mybatis.dynamic.sql.SqlColumn"));
        //$NON-NLS-1$
        topLevelClass.addImportedType(new FullyQualifiedJavaType("org.mybatis.dynamic.sql.SqlTable"));
        //$NON-NLS-1$
        topLevelClass.addImportedType(new FullyQualifiedJavaType("java.sql.JDBCType"));
        return topLevelClass;
    }

    private InnerClass buildInnerTableClass(TopLevelClass topLevelClass) {
        FullyQualifiedJavaType fqjt = new FullyQualifiedJavaType(sqlTableClassName);
        InnerClass innerClass = new InnerClass(fqjt.getShortName());
        innerClass.setVisibility(JavaVisibility.PUBLIC);
        innerClass.setStatic(true);
        innerClass.setFinal(true);
        //$NON-NLS-1$
        innerClass.setSuperClass(new FullyQualifiedJavaType("org.mybatis.dynamic.sql.SqlTable"));
        Method method = new Method(fqjt.getShortName());
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setConstructor(true);
        method.addBodyLine(//$NON-NLS-1$
        "super(\"" + escapeStringForJava(introspectedTable.getFullyQualifiedTableNameAtRuntime()) + //$NON-NLS-1$
        "\");");
        innerClass.addMethod(method);
        commentGenerator.addClassAnnotation(innerClass, introspectedTable, topLevelClass.getImportedTypes());
        return innerClass;
    }

    private Field calculateTableDefinition(TopLevelClass topLevelClass) {
        FullyQualifiedJavaType fqjt = new FullyQualifiedJavaType(sqlTableClassName);
        String fieldName = JavaBeansUtil.getValidPropertyName(sqlTableClassName);
        Field field = new Field(fieldName, fqjt);
        commentGenerator.addFieldAnnotation(field, introspectedTable, topLevelClass.getImportedTypes());
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setStatic(true);
        field.setFinal(true);
        StringBuilder initializationString = new StringBuilder();
        initializationString.append(//$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "new %s()", escapeStringForJava(sqlTableClassName)));
        field.setInitializationString(initializationString.toString());
        return field;
    }

    private void handleAliases(TopLevelClass topLevelClass, InnerClass innerClass, String tableFieldName) {
        // Standard MBG table alias
        String alias = introspectedTable.getFullyQualifiedTable().getAlias();
        if (addTableAlias && StringUtils.isNotBlank(alias) && StringUtils.isNotBlank(tableAliasFieldName)) {
            handleAlias(topLevelClass, innerClass, tableFieldName, tableAliasFieldName, alias);
        }
        // Extra aliases
        for (Map.Entry<Object, Object> entry : properties.entrySet()) {
            String key = (String) entry.getKey();
            String value = (String) entry.getValue();
            if (key.startsWith(introspectedTable.getFullyQualifiedTableNameAtRuntime() + ".")) {
                String aliasField = key.substring(introspectedTable.getFullyQualifiedTableNameAtRuntime().length() + 1);
                handleAlias(topLevelClass, innerClass, tableFieldName, aliasField, value);
            }
        }
    }

    private void handleAlias(TopLevelClass topLevelClass, InnerClass innerClass, String tableFieldName, String aliasFieldName, String alias) {
        FullyQualifiedJavaType fieldType = FullyQualifiedJavaType.getStringInstance();
        // tlc field
        Field field = new Field(aliasFieldName, fieldType);
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setStatic(true);
        field.setFinal(true);
        //$NON-NLS-1$
        field.setInitializationString(tableFieldName + "." + aliasFieldName);
        commentGenerator.addFieldAnnotation(field, introspectedTable, topLevelClass.getImportedTypes());
        topLevelClass.addField(field);
        // inner class field
        field = new Field(aliasFieldName, fieldType);
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setFinal(true);
        field.setInitializationString(String.format("\"%s\"", alias));
        innerClass.addField(field);
    }

    private void handleColumn(TopLevelClass topLevelClass, InnerClass innerClass, IntrospectedColumn column, String tableFieldName) {
        topLevelClass.addImportedType(column.getFullyQualifiedJavaType());
        FullyQualifiedJavaType fieldType = calculateFieldType(column);
        String fieldName = column.getJavaProperty();
        // tlc field
        Field field = new Field(fieldName, fieldType);
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setStatic(true);
        field.setFinal(true);
        //$NON-NLS-1$
        field.setInitializationString(tableFieldName + "." + fieldName);
        commentGenerator.addFieldAnnotation(field, introspectedTable, column, topLevelClass.getImportedTypes());
        topLevelClass.addField(field);
        // tlc field alias
        if (addAliasedColumns && StringUtils.isNotBlank(column.getTableAlias())) {
            field = new Field(column.getTableAlias() + StringUtils.capitalize(fieldName), fieldType);
            field.setVisibility(JavaVisibility.PUBLIC);
            field.setStatic(true);
            field.setFinal(true);
            //$NON-NLS-1$
            field.setInitializationString(tableFieldName + "." + fieldName);
            commentGenerator.addFieldAnnotation(field, introspectedTable, column, topLevelClass.getImportedTypes());
            topLevelClass.addField(field);
        }
        // inner class field
        field = new Field(fieldName, fieldType);
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setFinal(true);
        field.setInitializationString(calculateInnerInitializationString(column));
        innerClass.addField(field);
    }

    private FullyQualifiedJavaType calculateFieldType(IntrospectedColumn column) {
        FullyQualifiedJavaType typeParameter;
        if (column.getFullyQualifiedJavaType().isPrimitive()) {
            typeParameter = column.getFullyQualifiedJavaType().getPrimitiveTypeWrapper();
        } else {
            typeParameter = column.getFullyQualifiedJavaType();
        }
        //$NON-NLS-1$
        return new FullyQualifiedJavaType(String.format("SqlColumn<%s>", typeParameter.getShortName()));
    }

    private String calculateInnerInitializationString(IntrospectedColumn column) {
        StringBuilder initializationString = new StringBuilder();
        initializationString.append(//$NON-NLS-1$ //$NON-NLS-2$
        String.//$NON-NLS-1$ //$NON-NLS-2$
        format(//$NON-NLS-1$ //$NON-NLS-2$
        "column(\"%s\", JDBCType.%s", escapeStringForJava(getEscapedColumnName(column)), column.getJdbcTypeName()));
        if (StringUtility.stringHasValue(column.getTypeHandler())) {
            //$NON-NLS-1$
            initializationString.append(String.format(", \"%s\")", column.getTypeHandler()));
        } else {
            initializationString.append(')');
        }
        return initializationString.toString();
    }

    public static DynamicSqlSupportClassGenerator of(IntrospectedTable introspectedTable, CommentGenerator commentGenerator, String sqlTableClassSuffix, boolean addAliasedColumns, boolean addTableAlias, String tableAliasFieldName, Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
