package org.mismascotas.model;

import java.util.ArrayList;
import java.util.List;

public class ConsejosIniciales {

    public static List<Consejo> lista() {
        List<Consejo> consejos = new ArrayList<>();
        consejos.add(new Consejo("Perro", "Paseo diario", "Saca a pasear a tu perro al menos 30 minutos al día para mantener su peso y reducir el estrés."));
        consejos.add(new Consejo("Perro", "Vacuna antirrábica", "Aplica la vacuna antirrábica cada año; es obligatoria y protege a toda la familia."));
        consejos.add(new Consejo("Perro", "Desparasitación", "Desparasita a tu perro cada 3 meses, o según indique el veterinario."));
        consejos.add(new Consejo("Gato", "Arenero limpio", "Limpia el arenero todos los días; un gato puede dejar de usarlo si está sucio."));
        consejos.add(new Consejo("Gato", "Agua fresca", "Coloca el agua lejos de la comida; los gatos beben más cuando el agua está separada."));
        consejos.add(new Consejo("Gato", "Rascador", "Ofrece un rascador para que afile sus uñas sin dañar los muebles."));
        consejos.add(new Consejo("Ave", "Jaula amplia", "La jaula debe permitir que el ave abra completamente las alas."));
        consejos.add(new Consejo("Ave", "Corrientes de aire", "Evita poner la jaula cerca de ventanas abiertas o del aire acondicionado."));
        consejos.add(new Consejo("Ave", "Alimentación variada", "Combina semillas con frutas y verduras frescas lavadas."));
        consejos.add(new Consejo("Conejo", "Heno ilimitado", "El heno debe ser la base de su dieta; ayuda al desgaste de los dientes."));
        consejos.add(new Consejo("Conejo", "Manipulación", "Cárgalo sosteniendo siempre sus patas traseras; nunca de las orejas."));
        consejos.add(new Consejo("Conejo", "Ejercicio", "Déjalo salir de la jaula al menos 3 horas al día en un lugar seguro."));
        consejos.add(new Consejo("Otro", "Visita al veterinario", "Lleva a tu mascota a un control veterinario al menos una vez al año."));
        consejos.add(new Consejo("Otro", "Higiene del espacio", "Limpia su espacio cada semana para evitar hongos y parásitos."));
        return consejos;
    }
}
