/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntadventuregamenew;

/**
 *
 * @author tubas
 */
public class SahinMukusBSTNode <T> {

    T score;
    String username;
    String level;
    SahinMukusBSTNode<T> left;
    SahinMukusBSTNode<T> right;

    public SahinMukusBSTNode( String username, String level, T score) {
        this.score = score;
        this.username = username;
        this.level = level;
        this.left = null;
        this.right = null;
    }

}
