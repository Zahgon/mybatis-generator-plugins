package com.github.dcendents.mybatis.generator.plugin.annotation;

import java.util.List;
import lombok.NoArgsConstructor;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;

/**
 * Mybatis generator plugin to add annotations at the class level.
 */
@NoArgsConstructor
public class AddClassAnnotationsPlugin extends PluginAdapter {

    public static final String ANNOTATION_CLASS = "annotationClass";

    public static final String ANNOTATION_STRING = "annotationString";

    private String annotationClass;

    private String annotationString;

    @Override
    public boolean validate(List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean modelBaseRecordClassGenerated(TopLevelClass topLevelClass, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
