#include <stdio.h>

const int BASE_HORA = 2500;
const int HORA_ADICIONAL = 1000;
const int FRACCION = 150;

int calcularTarifa(int minutos) {
    int total = BASE_HORA;

    if (minutos > 60) {
        int horasAdicionales = (minutos - 60) / 60;
        int minutosAdicionales = (minutos - 60) % 60;

        total += horasAdicionales * HORA_ADICIONAL;

        if (minutosAdicionales > 0) {
            total += FRACCION;
        }
    }

    return total;
}

int main(void) {
    int cantidadAutos;
    int tiempo;
    int dineroTotal = 0;

    printf("Parqueadero AUTOMAN\n");
    printf("Ingrese el numero de vehiculos: ");
    scanf("%d", &cantidadAutos);

    for (int i = 0; i < cantidadAutos; i++) {
        printf("Ingrese el tiempo de estacionamiento en minutos para el vehiculo %d: ", i + 1);
        scanf("%d", &tiempo);
        dineroTotal += calcularTarifa(tiempo);
    }

    printf("Total recibido por el parqueadero: $%d\n", dineroTotal);
    return 0;
}
