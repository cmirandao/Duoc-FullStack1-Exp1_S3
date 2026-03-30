### Activity

Crea un microservicio que gestione el seguimiento de envíos de productos para mascotas. Implementa operaciones para registrar nuevos envíos, actualizar su estado y consultar la ubicación actual. Añade validaciones para los datos de los envíos.

### Local endpoints

getAll: http://localhost:8080/api/envios/listar

serachBy: http://localhost:8080/api/envios/rastrear/1

newDelivery: http://localhost:8080/api/envios/nuevo?product=Bozal&client=Marianela%20Gonzalez

updateStatus: http://localhost:8080/api/envios/actualizar?id=2&status=En+Camino&location=Reparto+Local