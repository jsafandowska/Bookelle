package com.bookelle.event.factory;

import com.bookelle.event.appointment.AppointmentEvent;
import com.bookelle.event.view.ClientView;
import com.bookelle.event.view.ClinicView;
import com.bookelle.event.view.EmployeeView;
import com.bookelle.event.view.ServiceTypeView;
import com.bookelle.model.Appointment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AppointmentEventFactory {

    public AppointmentEvent create(Appointment a) {
        return new AppointmentEvent(
                a.getId(),
                ClinicView.from(a.getClinic()),
                EmployeeView.from(a.getEmployee()),
                ClientView.from(a.getClient()),
                ServiceTypeView.from(a.getServiceType()),
                a.getDate(),
                a.getTime(),
                a.getStatus().name(),
                a.getCreatedAt()
        );
    }
    public AppointmentEvent complete(Appointment a) {
        return new AppointmentEvent(
                a.getId(),
                ClinicView.from(a.getClinic()),
                EmployeeView.from(a.getEmployee()),
                ClientView.from(a.getClient()),
                ServiceTypeView.from(a.getServiceType()),
                a.getDate(),
                a.getTime(),
                a.getStatus().name(),
                a.getCreatedAt()
        );
    }
    public AppointmentEvent cancel(Appointment a) {
        return new AppointmentEvent(
                a.getId(),
                ClinicView.from(a.getClinic()),
                EmployeeView.from(a.getEmployee()),
                ClientView.from(a.getClient()),
                ServiceTypeView.from(a.getServiceType()),
                a.getDate(),
                a.getTime(),
                a.getStatus().name(),
                a.getCreatedAt()
        );
    }
    public AppointmentEvent markNoShow(Appointment a) {
        return new AppointmentEvent(
                a.getId(),
                ClinicView.from(a.getClinic()),
                EmployeeView.from(a.getEmployee()),
                ClientView.from(a.getClient()),
                ServiceTypeView.from(a.getServiceType()),
                a.getDate(),
                a.getTime(),
                a.getStatus().name(),
                a.getCreatedAt()
        );
    }
}
