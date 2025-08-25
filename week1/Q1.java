import java.util.Scanner;

public class LCS3Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input strings
        String S1 = sc.nextLine();
        String S2 = sc.nextLine();
        String S3 = sc.nextLine();

        int lcsLength = findLCSLength(S1, S2, S3);
        System.out.println(lcsLength);
    }

    public static int findLCSLength(String S1, String S2, String S3) {
        int len1 = S1.length();
        int len2 = S2.length();
        int len3 = S3.length();

        int[][][] dp = new int[len1 + 1][len2 + 1][len3 + 1];

        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                for (int k = 1; k <= len3; k++) {
                    if (S1.charAt(i - 1) == S2.charAt(j - 1) && S1.charAt(i - 1) == S3.charAt(k - 1)) {
                        dp[i][j][k] = 1 + dp[i - 1][j - 1][k - 1];
                    } else {
                        dp[i][j][k] = Math.max(
                            Math.max(dp[i - 1][j][k], dp[i][j - 1][k]),
                            dp[i][j][k - 1]
                        );
                    }
                }
            }
        }

        return dp[len1][len2][len3];
    }
}

