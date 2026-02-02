package markup;

import java.util.List;

public class Strong extends AbstractMarkupElement implements Inline {
    public Strong(List<Inline> elements) {
        super(elements, "__", "strong", true);
    }
}