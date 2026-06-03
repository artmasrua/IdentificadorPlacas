import java.util.Scanner;


public class IdentificadorPlacas {
    public static void main(String[] args) {
        // Acre: MZN a NAG (20), NXR a NXT (3), OVG a OVG (1), OXP a OXP (1), QLU a QLZ (6), QWM a QWQ (5)
        // - Total placas nos intervalos: 36
        // Amazonas: JWF a JXY (46), NOI a NPB (20), OAA a OAO (15), OXM a OXM (1), PHA a PHZ (26), QZA a QZZ (26)
        // - Total placas nos intervalos: 134
        // Rondônia: NBB a NEH (85), OHL a OHW (12), OXL a OXL (1), QRA a QRA (1), QTA a QTJ (10), RSU a RSZ (6)
        // - Total placas nos intervalos: 115
        // A B C D E F G H I J K L M N O P Q R S T U V W X Y Z

        ListaDinamica<String> acre = new ListaDinamica<>();
        acre.inserir("OVG");
        acre.inserir("OXP");
        intervalo("QWM", "QWQ", acre);
        intervalo("MZN", "NAG", acre);
        intervalo("NXR", "NXT", acre);
        intervalo("QLU", "QLZ", acre);

        ListaDinamica<String> amazonas = new ListaDinamica<>();
        amazonas.inserir("OXM");
        intervalo("JWF","JXY",amazonas);
        intervalo("NOI","NPB",amazonas);
        intervalo("OAA","OAO",amazonas);
        intervalo("PHA","PHZ",amazonas);
        intervalo("QZA","QZZ",amazonas);

        ListaDinamica<String> rondonia = new ListaDinamica<>();
        rondonia.inserir("OXL");
        rondonia.inserir("QRA");
        intervalo("NBB","NEH",rondonia);
        intervalo("OHL","OHW",rondonia);
        intervalo("QTA","QTJ",rondonia);
        intervalo("RSU","RSZ",rondonia);

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a placa a ser analisada!");

        String placa = sc.nextLine();

        while (!placa.equals("")) {
            if (acre.buscar(placa)) {
                System.out.println("A placa é do Acre!");
            } else if (amazonas.buscar(placa)) {
                System.out.println("A placa é do Amazonas!");
            } else if (rondonia.buscar(placa)) {
                System.out.println("A placa é de Rondonia!");
            } else {
                System.out.println("Placa pertencente a outro estado!");
            }
            placa = sc.nextLine();
        }
    }

    public static void intervalo(String inicio, String fim, ListaDinamica<String> estado) {
        StringBuilder aux = new StringBuilder(inicio);
        while (!aux.toString().equals(fim)) {
            estado.inserir(aux.toString());
            if (aux.charAt(2) + 1 > 90) {
                if (aux.charAt(1) + 1 > 90) {
                    char newChar = (char) (aux.charAt(0) + 1);
                    aux.setCharAt(0, newChar);
                    aux.setCharAt(1, 'A');
                } else {
                    char newChar = (char) (aux.charAt(1) + 1);
                    aux.setCharAt(1, newChar);
                }
                aux.setCharAt(2, 'A');
            } else {
                char newChar = (char) (aux.charAt(2) + 1);
                aux.setCharAt(2, newChar);
            }
        }
        estado.inserir(fim);
    }
}