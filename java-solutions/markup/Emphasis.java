package markup;

import java.util.List;

public class Emphasis extends AbstractMarkupElement implements Inline {
    public Emphasis(List<Inline> elements) {
        super(elements, "*", "em", true);
    }
}