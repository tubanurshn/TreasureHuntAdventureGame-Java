/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntadventuregamenew;


import java.util.List;
import java.util.ArrayList;
import java.util.ArrayList;

/**
 *
 * @author tubas
 */
public class SahinMukusScoreBST <T extends Comparable<T>>{

    SahinMukusBSTNode<T> root;

    public SahinMukusScoreBST() {
        root = null;
    }

    public void insert( String username, String level, T score) {
        root = insertRec(root, username, level, score);
    }

    private SahinMukusBSTNode<T> insertRec(SahinMukusBSTNode<T> root,  String username, String level, T score) {
        if (root == null) {
            root = new SahinMukusBSTNode<>(username, level, score);
            return root;
        }

        if (score.compareTo(root.score) < 0) {
            root.left = insertRec(root.left, username, level, score);
        } else if (score.compareTo(root.score) > 0) {
            root.right = insertRec(root.right, username, level, score);
        }

        return root;
    }

    public void inOrderTraversal(SahinMukusBSTNode root, List<String> scores) {
    if (root != null) {
        inOrderTraversal(root.left, scores);
        scores.add(root.score + " ( " + root.level + ")");
        inOrderTraversal(root.right, scores);
    }
}

    public String findMin(SahinMukusBSTNode<T> root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.score + "( " + root.level + " )";
    }

    public String findMax(SahinMukusBSTNode<T> root) {
        while (root.right != null) {
            root = root.right;
        }
        return root.score + "( " + root.level + " )";
    }
}

