package org.example.productservicetest.models;

;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter

public abstract class BaseModel implements Serializable {

    protected long id;
    private Date createdAt;
}
