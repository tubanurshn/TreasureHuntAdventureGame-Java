/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntadventuregamenew;

/**
 *
 * @author tubas
 */
public class SahinMukusNodeDoubleLinkedList {
    String type; // "Hazine", "Tuzak", "Boş"
    int position; 
    String move;
    SahinMukusNodeDoubleLinkedList next;
    SahinMukusNodeDoubleLinkedList prev;

    SahinMukusNodeDoubleLinkedList(String type, int position, String move) {
        this.type = type;
        this.position = position;
        this.move = move;
    }
}
