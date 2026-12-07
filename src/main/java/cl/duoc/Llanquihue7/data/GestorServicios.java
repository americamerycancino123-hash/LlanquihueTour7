package cl.duoc.Llanquihue7.data;

import cl.duoc.Llanquihue7.model.ExcursionCultural;
import cl.duoc.Llanquihue7.model.PaseoLacustre;
import cl.duoc.Llanquihue7.model.RutaGastronomica;
import cl.duoc.Llanquihue7.model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    private List<ServicioTuristico> servicios = new ArrayList<>();


    public GestorServicios() {
        servicios.add(new RutaGastronomica("Sabores del Sur",4,3));
        servicios.add(new RutaGastronomica("Ruta del Kuchen",3,2));
        servicios.add(new PaseoLacustre("Paseo Lago Llanquihue",2,"Catamaran"));
        servicios.add(new PaseoLacustre("Atardecer en el Lago",2,"Bote a Motor"));
        servicios.add(new ExcursionCultural("Herencia Alemana",4,"Museo Colonial Aleman"));
    }

        public List <ServicioTuristico> getServicios (){
            return servicios;
        }
    }

