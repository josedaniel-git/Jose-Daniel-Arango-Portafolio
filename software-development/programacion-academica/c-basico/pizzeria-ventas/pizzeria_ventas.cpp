#include <stdio.h>

#define MAX_CLIENTES 500

int pedidos[MAX_CLIENTES][4];
int cobro[MAX_CLIENTES][4];

void leerPedido(int cliente) {
    printf("Cliente numero: %d\n", cliente + 1);
    printf("Seleccione tipo de masa (1. Delgada, 2. Gruesa): ");
    scanf("%d", &pedidos[cliente][1]);

    printf("Ingrese el numero de ingredientes (1-5): ");
    scanf("%d", &pedidos[cliente][2]);

    printf("Seleccione tamano (1. Pequena, 2. Mediana, 3. Grande): ");
    scanf("%d", &pedidos[cliente][3]);
}

int calcularValorMasa(int tipoMasa) {
    if (tipoMasa == 1) {
        return 3000;
    }
    return 4500;
}

int calcularValorIngredientes(int numIngredientes) {
    if (numIngredientes <= 2) {
        return 0;
    }
    return (numIngredientes - 2) * 500;
}

int calcularValorTamano(int tamano) {
    switch (tamano) {
        case 1: return 9000;
        case 2: return 13500;
        case 3: return 16500;
        default: return 0;
    }
}

void calcularCobro(int cliente) {
    cobro[cliente][0] = calcularValorMasa(pedidos[cliente][1]);
    cobro[cliente][1] = calcularValorIngredientes(pedidos[cliente][2]);
    cobro[cliente][2] = calcularValorTamano(pedidos[cliente][3]);
    cobro[cliente][3] = cobro[cliente][0] + cobro[cliente][1] + cobro[cliente][2];
}

void imprimirPedidos(int numClientes) {
    int totalDiario = 0;

    printf("\nResumen de ventas del dia:\n");
    printf("Cliente\tMasa\tIngredientes\tTamano\tTotal\n");

    for (int i = 0; i < numClientes; i++) {
        printf("%d\t%d\t%d\t\t%d\t%d\n", i + 1, cobro[i][0], cobro[i][1], cobro[i][2], cobro[i][3]);
        totalDiario += cobro[i][3];
    }

    printf("\nTotal vendido en el dia: %d\n", totalDiario);
}

int main() {
    int numClientes = 0;
    int continuar;

    do {
        if (numClientes >= MAX_CLIENTES) {
            printf("Se alcanzo el limite maximo de clientes.\n");
            break;
        }

        leerPedido(numClientes);
        calcularCobro(numClientes);
        numClientes++;

        printf("Desea ingresar otro cliente? (1: Si, 2: No): ");
        scanf("%d", &continuar);
    } while (continuar == 1);

    imprimirPedidos(numClientes);
    return 0;
}
