package markup;

import java.util.List;

public abstract class AbstractMarkupElement implements MarkupElement {
    protected final List<Inline> elements;
    protected final String markdownTag;
    protected final String htmlTag;
    protected final boolean hasCloseHtmlTag;

    protected AbstractMarkupElement(List<Inline> elements,
                                    String markdownTag,
                                    String htmlTag,
                                    boolean hasCloseHtmlTag) {
        this.elements = elements;
        this.markdownTag = markdownTag;
        this.htmlTag = htmlTag;
        this.hasCloseHtmlTag = hasCloseHtmlTag;
    }

    @Override
    public void toMarkdown(StringBuilder sb) {
        sb.append(markdownTag);
        for (MarkupElement element : elements) {
            element.toMarkdown(sb);
        }
        sb.append(markdownTag);
    }

    @Override
    public void toHtml(StringBuilder sb) {
        sb.append("<" + htmlTag + ">");
        for (MarkupElement element : elements) {
            element.toHtml(sb);
        }
        if (hasCloseHtmlTag) {
            sb.append("</" + htmlTag + ">");
        }
    }
}