/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package mtexamq2.productproj;

/**
 *
 * @author Aryan Puchimada
 */
public class ProductManager {

    // Calculates the product price after putting a discount.
    public double calculateDiscount(double cost, double percent) {
        return cost - (cost * percent / 100);
    }
}
