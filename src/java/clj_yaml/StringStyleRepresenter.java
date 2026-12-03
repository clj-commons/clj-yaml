package clj_yaml;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.DumperOptions.ScalarStyle;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;

public final class StringStyleRepresenter extends Representer {
    private final ScalarStyle stringStyle;

    public StringStyleRepresenter(DumperOptions options, ScalarStyle stringStyle) {
        super(options);
        this.stringStyle = stringStyle;
    }

    @Override
    protected Node representScalar(Tag tag, String value, ScalarStyle style) {
        if (style == ScalarStyle.PLAIN
                && objectToRepresent instanceof String
                && Tag.STR.equals(tag)) {
            style = stringStyle;
        }
        return super.representScalar(tag, value, style);
    }
}
