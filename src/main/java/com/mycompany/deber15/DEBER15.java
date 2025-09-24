/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.deber15;

/**
 *
 * @author User
 */
import java.util.HashMap;
public class DEBER15 {
    public static void main(String[] args) {
       
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre :", "Carlos");
        informacionPersonal.put("edad :", 30);
        informacionPersonal.put("ciudad :", "Cuenca");

        
        System.out.println("Ciudad actual: " + informacionPersonal.get("ciudad :"));
        informacionPersonal.put("ciudad :", "Quito"); // cambio de ciudad
        informacionPersonal.put("profesion :", "Abogado");

   
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono :", "0986099064");
        }

        informacionPersonal.remove("edad");

        System.out.println("\nContenido final del HashMap:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + "  " + informacionPersonal.get(clave));
        }
    }
}
