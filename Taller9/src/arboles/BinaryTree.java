package arboles;

import java.io.*;
import java.util.*;

public class BinaryTree {

    TreeNode root;
    Map<Integer, TreeNode> nodes = new HashMap<>();

    public void loadFromFile(String resourcePath) throws IOException {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream(resourcePath);

        if (is == null) {
            throw new FileNotFoundException("No se encontró el archivo: " + resourcePath);
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(is));

        int n = Integer.parseInt(br.readLine().trim());
        int[][] data = new int[n][4];

        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().split(";");
            data[i][0] = Integer.parseInt(parts[0]); // id
            data[i][1] = Integer.parseInt(parts[1]); // valor
            data[i][2] = Integer.parseInt(parts[2]); // izq
            data[i][3] = Integer.parseInt(parts[3]); // der

            nodes.put(data[i][0], new TreeNode(data[i][0], data[i][1]));
        }

        for (int[] d : data) {
            TreeNode current = nodes.get(d[0]);

            if (d[2] != -1)
                current.left = nodes.get(d[2]);

            if (d[3] != -1)
                current.right = nodes.get(d[3]);
        }

        root = nodes.get(0);
        br.close();
    }

    // PREORDEN
    public void preorden(TreeNode node) {
        if (node != null) {
            System.out.print(node.valor + " ");
            preorden(node.left);
            preorden(node.right);
        }
    }

    // INORDEN
    public void inorden(TreeNode node) {
        if (node != null) {
            inorden(node.left);
            System.out.print(node.valor + " ");
            inorden(node.right);
        }
    }

    // POSTORDEN
    public void postorden(TreeNode node) {
        if (node != null) {
            postorden(node.left);
            postorden(node.right);
            System.out.print(node.valor + " ");
        }
    }

    // POR NIVELES
    public void porNiveles() {
        if (root == null) return;

        Queue<TreeNode> cola = new LinkedList<>();
        cola.add(root);

        while (!cola.isEmpty()) {
            TreeNode actual = cola.poll();
            System.out.print(actual.valor + " ");

            if (actual.left != null) cola.add(actual.left);
            if (actual.right != null) cola.add(actual.right);
        }
    }
}
