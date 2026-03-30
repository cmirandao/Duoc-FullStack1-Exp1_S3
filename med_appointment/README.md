### Activity

Desarrolla un microservicio que facilite la reserva de citas médicas. Incluye funcionalidades para programar nuevas citas, cancelarlas y consultar la disponibilidad de horarios. Implementa validaciones para garantizar la integridad de los datos.

### Local endpoints

checkDisponibility: http://localhost:8080/api/citas/disponibilidad

makeAppointment: http://localhost:8080/api/citas/programar?patient=Sofia&specialist=General&dateAptm=2026-06-14&timeAptm=16:30

deleteAppointment: http://localhost:8080/api/citas/cancelar/1