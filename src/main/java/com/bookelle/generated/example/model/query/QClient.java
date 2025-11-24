package com.bookelle.generated.example.model.query;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.PathMetadata;
import com.querydsl.core.types.dsl.*;
import com.bookelle.model.Appointment;
import com.bookelle.model.Client;
import com.bookelle.model.QAppointment;
import com.bookelle.model.QPerson;

import javax.annotation.processing.Generated;

import static com.querydsl.core.types.PathMetadataFactory.forVariable;

/**
 * QClient is a Querydsl query type for Client
 */
@Generated("com.querydsl.codegen.DefaultEntitySerializer")
public class QClient extends EntityPathBase<Client> {

    private static final long serialVersionUID = 1864299806L;

    public static final com.bookelle.model.QClient client = new com.bookelle.model.QClient("client");

    public final QPerson _super = new QPerson(this);

    public final SetPath<Appointment, QAppointment> clientAppointments = this.<Appointment, QAppointment>createSet("clientAppointments", Appointment.class, QAppointment.class, PathInits.DIRECT2);


    public final DatePath<java.time.LocalDate> dateOfBirth = _super.dateOfBirth;


    public final StringPath email = _super.email;


    public final StringPath firstName = _super.firstName;


    public final NumberPath<Integer> id = _super.id;


    public final StringPath lastName = _super.lastName;


    public final StringPath phoneNumber = _super.phoneNumber;


    public final StringPath type = _super.type;


    public final NumberPath<Long> version = _super.version;

    public QClient(String variable) {
        super(Client.class, forVariable(variable));
    }

    public QClient(Path<? extends Client> path) {
        super(path.getType(), path.getMetadata());
    }

    public QClient(PathMetadata metadata) {
        super(Client.class, metadata);
    }

}

