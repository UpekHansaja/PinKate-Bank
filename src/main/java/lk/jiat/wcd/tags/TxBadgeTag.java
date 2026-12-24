package lk.jiat.wcd.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;
import lk.jiat.wcd.model.Transaction;

import java.io.IOException;

public class TxBadgeTag extends SimpleTagSupport {

    private Transaction transaction;

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    @Override
    public void doTag() throws JspException, IOException {

        if (transaction == null) return;

        String type = transaction.getType();
        String css;
        if (Transaction.DEPOSIT.equals(type)) {
            css = "badge badge-in";
        } else if (Transaction.WITHDRAW.equals(type)) {
            css = "badge badge-out";
        } else if (Transaction.TRANSFER.equals(type)) {
            css = "badge badge-transfer";
        } else {
            css = "badge";
        }

        String label = (type == null || type.isEmpty())
                ? ""
                : type.charAt(0) + type.substring(1).toLowerCase();

        getJspContext().getOut().println(
                "<span class=\"" + css + "\">" + label + "</span>"
        );
    }
}