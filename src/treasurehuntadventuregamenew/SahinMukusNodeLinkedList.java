/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntadventuregamenew;

/**
 *
 * @author tubas
 */
public class SahinMukusNodeLinkedList {
    String type; // "Hazine", "Tuzak", "Boş"
    int position; // 1, 2, 3...
    SahinMukusNodeLinkedList next; // Sonraki node

    SahinMukusNodeLinkedList(String type, int position) {
        this.type = type;
        this.position = position;
        this.next = null;
    }
}
