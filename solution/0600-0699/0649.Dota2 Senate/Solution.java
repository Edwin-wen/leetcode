// clang-format off
// ============================================================================
// 649. Dota2 参议院 - 方法一：双队列贪心模拟
//
// 【算法思路】
// 每位参议员的最优策略是：行使权利时，永久禁止当前排在自己之后（或下一轮最早出现）的最近一名敌方参议员，从而最大程度削减对方本轮及后续的行动次数。
// 使用两个队列 qr 和 qd 分别按出现顺序存放天辉（R）与夜魇（D）参议员的初始下标。只要两个队列均非空，每步同时弹出各自队首元素 r 和 d：
// 下标更小者代表在本轮中顺位靠前，他会先行动并将对方队首淘汰出局；随后胜出者进入下一轮排队，由于总人数为 n，将其下标加上 n 后重新压回对应队列队尾，以维持跨轮次的相对顺序。
// 循环直至某一队列清空，非空队列所属阵营即获胜。
//
// 【图示推演】
// 示例：senate = 「RDD」, n = 3
// 初始队列：qr = [0], qd = [1, 2]
// 第 1 步：弹出 r=0, d=1 -> 0 < 1，R 淘汰 D(1)，R 进下一轮：qr = [0+3] = [3], qd = [2]
// 第 2 步：弹出 r=3, d=2 -> 2 < 3，D 淘汰 R(3)，D 进下一轮：qr = [], qd = [2+3] = [5]
// qr 已空，夜魇阵营 Dire 获胜
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为参议员人数，每步都会永久淘汰一名参议员，循环最多执行 n 次。
// - 空间复杂度：O(n)，两个队列合计存储不超过 n 个下标。
// ============================================================================
// clang-format on

class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Deque<Integer> qr = new ArrayDeque<>();
        Deque<Integer> qd = new ArrayDeque<>();
        // 初始化天辉与夜魇两个下标队列
        for (int i = 0; i < n; ++i) {
            if (senate.charAt(i) == 'R') {
                qr.offer(i);
            } else {
                qd.offer(i);
            }
        }
        // 当双方队列均非空时持续模拟投票淘汰过程
        while (!qr.isEmpty() && !qd.isEmpty()) {
            if (qr.peek() < qd.peek()) {
                qr.offer(qr.peek() + n);
            // 队首下标较小者获胜并加上 n 重入队尾，另一方出局
            } else {
                qd.offer(qd.peek() + n);
            }
            qr.poll();
            qd.poll();
        }
        return qr.isEmpty() ? "Dire" : "Radiant";
    }
}