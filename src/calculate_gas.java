public class calculate_gas {
    double Fluid = 2500;
    int Top = 200;
    int CellSize = 150;
    public double CalP(double base){
        double top = base - Top; //2204

        double total = base - top; //2404-2204 =  200

        System.out.println(Fluid);
        double gas = Math.max(0, Math.min(Fluid, base) - top);
        return  gas / total *100;
    }

    public double Calvalum(double base){
        double top = base - Top;
        double dept  = Math.max(0,Math.min(Fluid,base))- top;
        if (dept <= 0){
            return 0;
        }
        double volume= CellSize*CellSize*dept;


        return volume;
    }

    public void setF(double f){
        Fluid = f;
        System.out.println(Fluid);
    }

}
