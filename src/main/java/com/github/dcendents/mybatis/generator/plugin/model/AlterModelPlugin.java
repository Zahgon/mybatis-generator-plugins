package com.github.dcendents.mybatis.generator.plugin.model;

import java.util.List;
import java.util.regex.Pattern;
import lombok.NoArgsConstructor;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;

/**
 * Mybatis generator plugin to modify the generated model.
 */
@NoArgsConstructor
public class AlterModelPlugin extends PluginAdapter {

    public static final String TABLE_NAME = "fullyQualifiedTableName";

    public static final String ADD_INTERFACES = "addInterfaces";

    private String tableName;

    private String[] addInterfaces;

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean tableMatches(IntrospectedTable introspectedTable) {
        return tableName.equals(introspectedTable.getFullyQualifiedTableNameAtRuntime()) || Pattern.matches(tableName, introspectedTable.getFullyQualifiedTableNameAtRuntime());
    }

    @Override
    public boolean modelBaseRecordClassGenerated(TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
