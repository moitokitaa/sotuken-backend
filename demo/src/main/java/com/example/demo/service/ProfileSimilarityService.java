package com.example.demo.service;

import com.example.demo.entity.Profile;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfileSimilarityService {
        // 類似プロフィール抽出
        public List<Profile> findSimilar(Profile base,
                        List<Profile> allProfiles,
                        int limit) {
                String baseText = base.getIntroduction();
                return allProfiles.stream()
                                // 自分自身は除外
                                .filter(p -> !p.getId().equals(base.getId()))
                                // 類似度でソート（距離が小さいほど似ている）
                                .sorted(Comparator.comparingInt(
                                                p -> levenshtein(baseText, p.getIntroduction())))
                                // 上位 limit 件
                                .limit(limit)
                                .collect(Collectors.toList());
        }

        // レーベンシュタイン距離
        private int levenshtein(String a, String b) {
                if (a == null || b == null)
                        return Integer.MAX_VALUE;
                int[][] dp = new int[a.length() + 1][b.length() + 1];
                for (int i = 0; i <= a.length(); i++)
                        dp[i][0] = i;
                for (int j = 0; j <= b.length(); j++)
                        dp[0][j] = j;
                for (int i = 1; i <= a.length(); i++) {
                        for (int j = 1; j <= b.length(); j++) {
                                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                                dp[i][j] = Math.min(
                                                Math.min(
                                                                dp[i - 1][j] + 1,
                                                                dp[i][j - 1] + 1),
                                                dp[i - 1][j - 1] + cost);
                        }
                }
                return dp[a.length()][b.length()];
        }
}