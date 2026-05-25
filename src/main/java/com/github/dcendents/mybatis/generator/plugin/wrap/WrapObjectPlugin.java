package com.github.dcendents.mybatis.generator.plugin.wrap;

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TopLevelClass;

@NoArgsConstructor
public class WrapObjectPlugin extends PluginAdapter {

    public static final String TABLE_NAME = "fullyQualifiedTableName";

    public static final String OBJECT_CLASS = "objectClass";

    public static final String OBJECT_FIELD_NAME = "objectFieldName";

    public static final String INCLUDES = "includes";

    public static final String EXCLUDES = "excludes";

    private String tableName;

    private Class<?> objectClass;

    @Getter(AccessLevel.PACKAGE)
    private Set<String> includes = new HashSet<>();

    @Getter(AccessLevel.PACKAGE)
    private Set<String> excludes = new HashSet<>();

    @Getter(AccessLevel.PACKAGE)
    private String objectFieldName;

    @Getter(AccessLevel.PACKAGE)
    private Set<String> gettersToWrap = new HashSet<>();

    @Getter(AccessLevel.PACKAGE)
    private Set<String> settersToWrap = new HashSet<>();

    @Getter(AccessLevel.PACKAGE)
    private Map<String, String> wrappedGetters = new HashMap<>();

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean tableMatches(IntrospectedTable introspectedTable) {
        return tableName.equals(introspectedTable.getFullyQualifiedTableNameAtRuntime());
    }

    @Override
    public boolean modelBaseRecordClassGenerated(TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean modelFieldGenerated(Field field, TopLevelClass topLevelClass, IntrospectedColumn introspectedColumn, IntrospectedTable introspectedTable, ModelClassType modelClassType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean wrapField(Field field) {
        if (includes.contains(field.getName()) || (includes.isEmpty() && !excludes.contains(field.getName()))) {
            return objectClassHasFieldGetter(field);
        }
        return false;
    }

    private boolean objectClassHasFieldGetter(Field field) {
        FullyQualifiedJavaType type = field.getType();
        String prefix = type.isPrimitive() && type.getShortName().equals("boolean") ? "is" : "get";
        String capitalized = StringUtils.capitalize(field.getName());
        String getterName = prefix + capitalized;
        String setterName = "set" + capitalized;
        String wrappedGetter = getterName;
        if (hasGetter(getterName)) {
            gettersToWrap.add(getterName);
            settersToWrap.add(setterName);
            wrappedGetters.put(getterName, wrappedGetter);
            return true;
        }
        // Check for possibility of boolean mismatch field (Boolean/boolean)
        if (type.isPrimitive() && type.getShortName().equals("boolean") && hasGetter("get" + capitalized)) {
            gettersToWrap.add(getterName);
            settersToWrap.add(setterName);
            wrappedGetters.put(getterName, "get" + capitalized);
            return true;
        } else if (!type.isPrimitive() && type.getFullyQualifiedName().equals("java.lang.Boolean") && hasGetter("is" + capitalized)) {
            gettersToWrap.add(getterName);
            settersToWrap.add(setterName);
            wrappedGetters.put(getterName, "is" + capitalized);
            return true;
        }
        return false;
    }

    private boolean hasGetter(String getterName) {
        try {
            objectClass.getMethod(getterName);
            return true;
        } catch (NoSuchMethodException ex) {
            return false;
        }
    }

    @Override
    public boolean modelGetterMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedColumn introspectedColumn, IntrospectedTable introspectedTable, ModelClassType modelClassType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean modelSetterMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedColumn introspectedColumn, IntrospectedTable introspectedTable, ModelClassType modelClassType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
