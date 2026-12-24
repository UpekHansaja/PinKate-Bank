package lk.jiat.wcd.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.TagSupport;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class MoneyTag extends TagSupport {

    private BigDecimal value;

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    @Override
    public int doStartTag() throws JspException {

        try {

            Object init = pageContext.getServletContext()
                    .getInitParameter("currencySymbol");
            String currency = (init != null) ? init.toString() : "LKR";

            String formatted;
            if (value == null) {
                formatted = "0.00";
            } else {
                NumberFormat nf = NumberFormat.getNumberInstance(
                        new Locale("en", "LK"));
                nf.setMinimumFractionDigits(2);
                nf.setMaximumFractionDigits(2);
                formatted = nf.format(value);
            }

            pageContext.getOut().println(
                    "<span class=\"money\">" + currency + " " + formatted + "</span>"
            );

        } catch (IOException e) {
            throw new JspException(e);
        }

        return SKIP_BODY;
    }

    @Override
    public int doEndTag() throws JspException {
        return EVAL_PAGE;
    }
}