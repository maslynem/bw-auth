package ru.boardworld.auth_service.exception.errorCode.details;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import ru.boardworld.commons.rest.exception.model.ApiErrorDetails;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@FieldNameConstants
@AllArgsConstructor
public class AlreadyExistsDetails extends ApiErrorDetails {
    private String value;
}
