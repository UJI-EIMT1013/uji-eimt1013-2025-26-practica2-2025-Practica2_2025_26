import org.junit.Assert;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class practica2Test {

    final static private String [][] vEquivalentesCasos = {{}, {"A"}, {"A", "B"}, {"A", "A", "B"}, {"A", "B", "B"}, {"A", "A", "B", "B"}, {"A", "B", "C", "D"}};

    final static private String [][] vAgruparRepetidosCasos = {{}, {"A"}, {"A", "B"}, {"A", "A", "B"}, {"A", "B", "B"}, {"A", "B","C"},
            {"A","A","A","B","B","C"},{"A","A","A","B","B","C","C","C","C"},{"A","A","A","B","C","C","C","C"},
            {"A","A","B","C","D","D","D","E","E"}, {"A","B","C","D","D","D","E","E"},{"A","A","B","C","D","D","E","E"},
            {"A","A","B","C","D","D","D","E"}, {"A","A","B","C","B","D","D","D","E","E"}};

    static private <T> List<List<T>> permutaciones(List<T> vec) {
        List<List<T>> resultado = new LinkedList<>();

        if (vec.size() > 0) {
            List<T> aux = new LinkedList<>();
            aux.add(vec.get(0));
            resultado.add(aux);

            for (int i = 1; i < vec.size(); i++) {
                while (resultado.get(0).size() == i) {
                    for (int k = 0; k <= resultado.get(0).size(); k++) {
                        aux = new LinkedList<>(resultado.get(0));
                        aux.add(k, vec.get(i));
                        resultado.add(aux);
                    }
                    resultado.remove(0);
                }
            }
        } else
            resultado.add(new LinkedList<>());
        return resultado;
    }

    static private boolean[] crearMascara(int talla){
        return new boolean[talla];
    }

    static private boolean incrementaMascara(boolean mascara[]) {
        boolean propagar = false;
        int pos = 0;
        do {
            if (mascara[pos] == true) {
                mascara[pos] = false;
                propagar = true;
            } else {
                mascara[pos] = true;
                propagar = false;
            }
            pos++;
        } while (propagar && (pos < mascara.length));

        return (!propagar || pos != mascara.length);
    }

    static private <T> List<List<T>> todasSublistas(List<T> semilla) {
        List<List<T>> resultado = new LinkedList<>();

        boolean mascara[] = crearMascara(semilla.size());

        do {
            List<T> aux = new LinkedList<>();
            for(int i= 0; i < mascara.length; i++) {
                if (mascara[i])
                    aux.add(semilla.get(i));
            }
            resultado.add(aux);

        } while(incrementaMascara(mascara));

        return resultado;

    }

    static private <T> List<List<T>> permutacionesCompletas(List<T> semilla){
        List<List<T>> resultado = new LinkedList<>();

        List<List<T>> sublistas = todasSublistas(semilla);
        for(List<T> sub: sublistas)
            resultado.addAll(permutaciones(sub));


        return resultado;
    }

    static private <T> List<T> aplanar(List<List<T>> listas) {
        List<T> resultado = new LinkedList<>();

        for(List<T> l: listas)
            resultado.addAll(l);

        return resultado;
    }

    private static<T> List<T> comprobarAgrupar (List<T> l) {
        HashMap<T,Integer> elems = new HashMap<>();
        ArrayList<T> claves = new ArrayList<>();
        for (T elem: l) {
            if (!elems.containsKey(elem)) {
                elems.put(elem, 1);
                claves.add(elem);
            }
            else
                elems.put(elem, elems.get(elem) + 1);
        }
        ArrayList<T> res = new ArrayList<>();
        for (T elem: claves) {
            int n=elems.get(elem);
            for (int k=0; k<n; k++)
                res.add(elem);
        }
        return res;
    }
    static private <T> List<List<T>> convertirMatriz(T[][] vec)
    {
        List<List<T>> resultado = new LinkedList<>();
        for (T[] elem: vec)
            resultado.add(Arrays.asList(elem));

        return resultado;
    }


    @org.junit.Test
    public void igualesTest() {
        int cuenta = 0;
        for (int i = 0; i < vEquivalentesCasos.length; i++)
            for (int j = i; j < vEquivalentesCasos.length; j++) {
                List<String> casoA;
                List<String> casoB;

                //casoA = permutaciones(Arrays.asList(vEquivalentesCasos[i]));
                casoA = Arrays.asList(vEquivalentesCasos[i]);
                if (i == j)
                    casoB = casoA;
                else
                    casoB = Arrays.asList(vEquivalentesCasos[j]);

                if (casoA.isEmpty() && casoB.isEmpty()) {
                    System.out.println("\nPrueba " + cuenta);
                    System.out.println("Entrada");
                    System.out.println("  l1 : " + casoA + " iterador en posición 0");
                    System.out.println("  l2 : " + casoB + " iterador en posición 0");
                    System.out.println("Salida esperada: true");
                    boolean resultado = practica2.iguales(casoA.listIterator(), casoB.listIterator());
                    System.out.println("Salida");
                    System.out.println("  " + resultado);
                    Assert.assertTrue(resultado);
                    cuenta++;
                } else if (casoB.isEmpty()) {
                    for (int k = 0; k < casoA.size(); k++) {
                        ListIterator<String> itA = casoA.listIterator(k);
                        System.out.println("\nPrueba " + cuenta);
                        System.out.println("Entrada");
                        System.out.println("  l1 : " + casoA + " iterador en posición " + k);
                        System.out.println("  l2 : " + casoB + " iterador en posición 0");
                        System.out.println("Salida esperada: false");
                        boolean resultado = practica2.iguales(itA, casoB.listIterator());
                        System.out.println("Salida");
                        System.out.println("  " + resultado);
                        Assert.assertFalse(resultado);
                        cuenta++;
                    }
                } else if (casoA.isEmpty()) {
                    for (int k = 0; k < casoB.size(); k++) {
                        ListIterator<String> itB = casoB.listIterator(k);
                        System.out.println("\nPrueba " + cuenta);
                        System.out.println("Entrada");
                        System.out.println("  l1 : " + casoA + " iterador en posición 0");
                        System.out.println("  l2 : " + casoB + " iterador en posición " + k);
                        System.out.println("Salida esperada: false");
                        boolean resultado = practica2.iguales(casoA.listIterator(), itB);
                        System.out.println("Salida");
                        System.out.println("  " + resultado);
                        Assert.assertFalse(resultado);
                        cuenta++;
                    }
                } else {
                    for (int k = 0; k < casoA.size(); k++) {
                        ListIterator<String> itA = casoA.listIterator(k);
                        for (int kk = 0; kk < casoB.size(); kk++) {
                            ListIterator<String> itB = casoB.listIterator(kk);

                            System.out.println("\nPrueba " + cuenta);
                            System.out.println("Entrada");
                            System.out.println("  l1 : " + casoA + " iterador en posición " + k);
                            System.out.println("  l2 : " + casoB + " iterador en posición " + kk);
                            System.out.println("Salida esperada");
                            if (i == j)
                                System.out.println("  true");
                            else
                                System.out.println("  false");

                            boolean resultado = practica2.iguales(itA, itB);
                            System.out.println("Salida");
                            System.out.println("  " + resultado);
                            if (i == j)
                                Assert.assertTrue(resultado);
                            else
                                Assert.assertFalse(resultado);
                            cuenta++;

                        }
                    }
                }
            }

        System.out.println("Se han probado " + cuenta + " casos\nFIN");
    }

    private String[][] vSemillasInvierteTest = {{"A"}, {"B", "C"}, {"D", "E", "F"}, {"A", "B", "D"}};

    static private List<String> invertirTest(List<String> l) {
        List<String> resultado = new LinkedList<>();
        for (String elem: l)
            resultado.add(0,elem);

        return resultado;
    }

    @org.junit.Test
    public void invierteTest () {
        List<List<String>> aux = convertirMatriz(vSemillasInvierteTest);

        List<List<List<String>>> permutaciones = permutacionesCompletas(aux);

        int cuenta = 0;
        for (List<List<String>> perm: permutaciones) {
            List<String> caso = aplanar(perm);
            List<String> esperado = invertirTest(caso);

            for(int i = 0; i <= caso.size(); i++) {
                List<String> actual = new LinkedList<>(caso);
                ListIterator<String> iter = actual.listIterator(i);

                System.out.println("\nPrueba " + cuenta);
                System.out.println("Entrada");
                System.out.println("  Iterador de  " + actual + " en posicion " + iter.nextIndex());
                System.out.println("Salida esperada");
                System.out.println("  " + esperado);

                practica2.invierte(iter);
                System.out.println("Salida:");
                System.out.println("  " + actual);

                assertEquals(esperado, actual);
                cuenta++;
            }
        }

        System.out.println("Se han probado " + cuenta + " casos\nFIN");
    }


    static private <T extends Comparable<T>> boolean estaOrdenado(List<T> l,  List<T> caso) {
        if (l.size() != caso.size())
            return false;

        if (l.size() < 2)
            return true;


        Iterator<T> iter = l.iterator();
        T previo = iter.next();
        while (iter.hasNext()) {
            T actual = iter.next();
            if (previo.compareTo(actual) > 0)
                return false;
            actual = previo;
        }

        List<T> ref = new LinkedList<>(caso);

        for (T e: l) {
            if (!ref.contains(e))
                return false;
            ref.remove(e);
        }

        return true;
    }

    static Integer[][] vSemillasOrdenarTest = {{0}, {1, 2, 3}, {4, 4, 5, 6}, {7, 8, 3} , {2, 10}};

    @org.junit.Test
    public void ordenarTest() {
        List<List<Integer>> aux = convertirMatriz(vSemillasOrdenarTest);
        List<List<List<Integer>>> permutaciones = permutacionesCompletas(aux);

        int cuenta = 0;
        for (List<List<Integer>> perm: permutaciones) {
            List<Integer> caso = aplanar(perm);

            System.out.println("\nPrueba " + cuenta);
            if (caso.size()== 0) {
                System.out.println("Entrada");
                System.out.println("  " + caso + " con iterador en posicion " + 0);

                List<Integer> resultado = practica2.ordenar(caso.listIterator());
                System.out.println("Salida:");
                System.out.println("  " + resultado);

                boolean ok = estaOrdenado(resultado, caso);
                if (!ok)
                    System.out.println("  El resultado no está ordenado");
                assertTrue(ok);
                cuenta++;
            }
            else {
                for (int k = 0; k < caso.size(); k++) {
                    ListIterator<Integer> it = caso.listIterator(k);

                    System.out.println("Entrada");
                    System.out.println("  " + caso + " con iterador en posicion " + k);

                    List<Integer> resultado = practica2.ordenar(it);
                    System.out.println("Salida:");
                    System.out.println("  " + resultado);

                    boolean ok = estaOrdenado(resultado, caso);
                    if (!ok)
                        System.out.println("  El resultado no está ordenado");
                    assertTrue(ok);
                    cuenta++;
                }
            }
        }
        System.out.println("Se han probado " + cuenta + " casos\nFIN");

    }

    @org.junit.Test
    public void agruparRepetidosTest () {
        int cuenta=1;
        for (int i=0; i<vAgruparRepetidosCasos.length; i++) {
            List<String> caso = new ArrayList<>();
            caso = Arrays.asList(vAgruparRepetidosCasos[i]);
            for (int j=0; j<caso.size()-1; j++) {
                List<String> copia = new ArrayList<>(caso);
                Collections.shuffle(copia);
                System.out.println("Caso "+cuenta);
                System.out.println("Entrada: "+copia.toString());
                practica2.agruparRepetidos(copia.listIterator());
                System.out.println("Obtenido: "+copia.toString());
                List<String> esperado  = comprobarAgrupar(copia);
                System.out.println("Esperado: "+esperado.toString());
                assertEquals(esperado,copia);
                cuenta++;
            }
        }
    }


}
