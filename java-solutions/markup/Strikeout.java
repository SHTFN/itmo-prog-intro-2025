package markup;

import java.util.List;

public class Strikeout extends AbstractMarkupElement implements Inline {
    public Strikeout(List<Inline> elements) {
        super(elements, "~", "s", true);
    }
}