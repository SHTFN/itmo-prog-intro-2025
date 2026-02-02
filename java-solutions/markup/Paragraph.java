package markup;

import java.util.List;

public class Paragraph extends AbstractMarkupElement implements Block {
    public Paragraph(final List<Inline> elements) {
        super(elements, "", "p", true);
    }
}