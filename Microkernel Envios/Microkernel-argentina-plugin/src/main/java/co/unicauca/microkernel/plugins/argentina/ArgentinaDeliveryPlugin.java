package co.unicauca.microkernel.plugins.argentina;

import co.unicauca.microkernel.common.entities.Delivery;
import co.unicauca.microkernel.common.interfaces.IDeliveryPlugin;

public class ArgentinaDeliveryPlugin implements IDeliveryPlugin {

    /**
     * Calcula el costo de envío para El Salvador.
     * La lógica de negocio: se cobra por cada 500 km, 3.5 dólares.
     * 
     * @param delivery envío con la información del producto y distancia
     * @return costo del envío en dólares
     */
    @Override
    public double calculateCost(Delivery delivery) {
        
        double distance = delivery.getDistance();
        
        // Calcular cuántos tramos de 500 km se necesitan
        // Math.ceil redondea hacia arriba: si son 200 km, será 1 tramo
        double tramos = Math.ceil(distance / 500.0);
        
        // Cada tramo cuesta 3.5 dólares
        double cost = tramos * 3.5;
        
        return cost;
    }
}