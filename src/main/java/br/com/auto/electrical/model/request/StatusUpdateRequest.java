package br.com.auto.electrical.model.request;

import br.com.auto.electrical.model.enumeration.ServiceCarStatusEnum;
import jakarta.validation.constraints.NotNull;

public class StatusUpdateRequest {
    @NotNull(message = "O novo status é obrigatório")
    private ServiceCarStatusEnum newStatus;

    private String comment;

    public ServiceCarStatusEnum getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(ServiceCarStatusEnum newStatus) {
        this.newStatus = newStatus;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
