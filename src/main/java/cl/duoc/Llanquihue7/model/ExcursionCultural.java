package cl.duoc.Llanquihue7.model;


public class ExcursionCultural extends ServicioTuristico{
    private String LugarHistorico;

    public ExcursionCultural(String nombre,int duracionHoras, String LugarHistorico) {
        super(nombre, duracionHoras);
        this.LugarHistorico = LugarHistorico;
    }
    public String getLugarHistorico() {
        return LugarHistorico;
    }
    public void setLugarHistorico (String LugarHistorico) {
        this.LugarHistorico = LugarHistorico;
    }
        @Override
        public void mostrarInformacion(){
            System.out.println("[ExcursionCultural]" + getNombre() + "|" + getDuracionHoras() + " horas|" + LugarHistorico);
    }
}
