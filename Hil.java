package cnslab;

import java.util.*;

public class Hil {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] key = new int[3][3];
        int[][] msg = new int[3][1];
        int[][] cipher = new int[3][1];
        int[][] inv = new int[3][3];
        int[][] plain = new int[3][1];

        System.out.println("Enter 3x3 key:");
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                key[i][j] = sc.nextInt();

        System.out.print("Enter 3-letter string: ");
        String s = sc.next().toUpperCase();

        for (int i = 0; i < 3; i++)
            msg[i][0] = s.charAt(i) - 65;

        // encrypt
        for (int i = 0; i < 3; i++) {
            cipher[i][0] = 0;
            for (int k = 0; k < 3; k++)
                cipher[i][0] += key[i][k] * msg[k][0];
            cipher[i][0] = (cipher[i][0] % 26 + 26) % 26;
        }

        System.out.print("Encrypted: ");
        for (int i = 0; i < 3; i++)
            System.out.print((char) (cipher[i][0] + 65));

        // determinant
        int det = (key[0][0] * (key[1][1] * key[2][2] - key[1][2] * key[2][1])
                - key[0][1] * (key[1][0] * key[2][2] - key[1][2] * key[2][0])
                + key[0][2] * (key[1][0] * key[2][1] - key[1][1] * key[2][0])) % 26;
        det = (det + 26) % 26;

        // mod inverse of det
        int detInv = -1;
        for (int i = 1; i < 26; i++)
            if ((det * i) % 26 == 1) detInv = i;

        if (detInv == -1) {
            System.out.println("\nNot invertible");
            sc.close();
            return;
        }

        // adjoint (already transposed in these formulas)
        int[][] adj = new int[3][3];

        adj[0][0] = (key[1][1] * key[2][2] - key[1][2] * key[2][1]);
        adj[0][1] = (key[0][2] * key[2][1] - key[0][1] * key[2][2]);
        adj[0][2] = (key[0][1] * key[1][2] - key[0][2] * key[1][1]);

        adj[1][0] = (key[1][2] * key[2][0] - key[1][0] * key[2][2]);
        adj[1][1] = (key[0][0] * key[2][2] - key[0][2] * key[2][0]);
        adj[1][2] = (key[0][2] * key[1][0] - key[0][0] * key[1][2]);

        adj[2][0] = (key[1][0] * key[2][1] - key[1][1] * key[2][0]);
        adj[2][1] = (key[0][1] * key[2][0] - key[0][0] * key[2][1]);
        adj[2][2] = (key[0][0] * key[1][1] - key[0][1] * key[1][0]);

        // Fix negative modulo values
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                adj[i][j] = (adj[i][j] % 26 + 26) % 26;

        // REMOVED: The redundant explicit transpose block that was here.

        // inverse matrix
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                inv[i][j] = (adj[i][j] * detInv) % 26;

        // decrypt
        for (int i = 0; i < 3; i++) {
            plain[i][0] = 0;
            for (int k = 0; k < 3; k++)
                plain[i][0] += inv[i][k] * cipher[k][0];
            plain[i][0] = (plain[i][0] % 26 + 26) % 26;
        }

        System.out.print("\nDecrypted: ");
        for (int i = 0; i < 3; i++)
            System.out.print((char) (plain[i][0] + 65));
            
        System.out.println();
        sc.close();
    }
}