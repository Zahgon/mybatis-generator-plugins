package com.github.dcendents.mybatis.generator.plugin.locking;

import java.util.List;
import java.util.regex.Pattern;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;

/**
 * Mybatis generator plugin to add update statements with optimistic locking.
 */
@NoArgsConstructor
public class OptimisticLockingPlugin extends PluginAdapter {

    public static final String TABLE_NAME = "fullyQualifiedTableName";

    public static final String LOCK_COLUMN = "lockColumn";

    public static final String LOCK_COLUMN_FUNCTION = "lockColumnFunction";

    private String tableName;

    private String lockColumn;

    private String lockColumnFunction;

    static final String METHOD_SUFFIX = "WithOptimisticLocking";

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean tableMatches(IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithoutBLOBsMethodGenerated(Method method, Interface interfaze, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean clientUpdateByPrimaryKeyWithoutBLOBsMethodGenerated(Method method, TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Method addMethod(Method method, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    IntrospectedColumn getColumn(IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
