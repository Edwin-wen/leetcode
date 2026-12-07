// clang-format off
// ============================================================================
// 488. 祖玛游戏 - 方法一：位压缩状态 + 栈消去 BFS
//
// 【题目描述】
// 你正在参与祖玛游戏的一个变种。
//
// 在这个祖玛游戏变体中，桌面上有 一排 彩球，每个球的颜色可能是：红色 'R'、黄色 'Y'、蓝色 'B'、绿色 'G' 或白色 'W' 。你的手中也有一些彩球。
//
// 你的目标是 清空 桌面上所有的球。每一回合：
//
// - 从你手上的彩球中选出 任意一颗 ，然后将其插入桌面上那一排球中：两球之间或这一排球的任一端。
//
// - 接着，如果有出现 三个或者三个以上 且 颜色相同 的球相连的话，就把它们移除掉。
//
// - 如果这种移除操作同样导致出现三个或者三个以上且颜色相同的球相连，则可以继续移除这些球，直到不再满足移除条件。
//
// - 如果桌面上所有球都被移除，则认为你赢得本场游戏。
//
// - 重复这个过程，直到你赢了游戏或者手中没有更多的球。
//
// 给你一个字符串 board ，表示桌面上最开始的那排球。另给你一个字符串 hand ，表示手里的彩球。请你按上述操作步骤移除掉桌上所有球，计算并返回所需的 最少 球数。如果不能移除桌上所有的球，返回 -1 。
//
// 示例 1：
//
// 输入：board = "WRRBBW", hand = "RB"
// 输出：-1
// 解释：无法移除桌面上的所有球。可以得到的最好局面是：
// - 插入一个 'R' ，使桌面变为 WRRRBBW 。WRRRBBW -> WBBW
// - 插入一个 'B' ，使桌面变为 WBBBW 。WBBBW -> WW
// 桌面上还剩着球，没有其他球可以插入。
//
// 示例 2：
//
// 输入：board = "WWRRBBWW", hand = "WRBRW"
// 输出：2
// 解释：要想清空桌面上的球，可以按下述步骤：
// - 插入一个 'R' ，使桌面变为 WWRRRBBWW 。WWRRRBBWW -> WWBBWW
// - 插入一个 'B' ，使桌面变为 WWBBBWW 。WWBBBWW -> WWWW -> empty
// 只需从手中出 2 个球就可以清空桌面。
//
// 示例 3：
//
// 输入：board = "G", hand = "GGGGG"
// 输出：2
// 解释：要想清空桌面上的球，可以按下述步骤：
// - 插入一个 'G' ，使桌面变为 GG 。
// - 插入一个 'G' ，使桌面变为 GGG 。GGG -> empty
// 只需从手中出 2 个球就可以清空桌面。
//
// 示例 4：
//
// 输入：board = "RBYYBBRRB", hand = "YRBGB"
// 输出：3
// 解释：要想清空桌面上的球，可以按下述步骤：
// - 插入一个 'Y' ，使桌面变为 RBYYYBBRRB 。RBYYYBBRRB -> RBBBRRB -> RRRB -> B
// - 插入一个 'B' ，使桌面变为 BB 。
// - 插入一个 'B' ，使桌面变为 BBB 。BBB -> empty
// 只需从手中出 3 个球就可以清空桌面。
//
// 提示：
//
// - 1 <= board.length <= 16
//
// - 1 <= hand.length <= 5
//
// - board 和 hand 由字符 'R'、'Y'、'B'、'G' 和 'W' 组成
//
// - 桌面上一开始的球中，不会有三个及三个以上颜色相同且连着的球
//
// 【算法思路】
// 将桌面与排序后的手球按每颗球 3 比特编码压缩进 64 位整数 long（R/G/B/W/Y 对应 1..5），利用位运算与数组缓冲快速生成手球去重列表与可插入位置，并用 HashSet<Long> 判重执行 BFS。
// 插入前通过 pruningCheck 剪枝（仅允许插在同色球旁或首步插在两颗同色球之间），随后在 updateBoard 中以位编码栈单趟完成三连消及连锁消除，桌面位编码归零即返回步数。
//
// 【图示推演】
// 位编码示例（低位起每 3 bit 一球）：
// 手球排序后按 bit 位依次取出，currBall != prevBall 时才生成分支（同色去重）
// insert 后进入 updateBoard 栈模拟：若栈顶连续 3 颗相同颜色且遇不同色球 curr，则右移 9~12 bit 弹栈消除
// 若消除后桌面 long 编码 == 0，立即返回当前步数 k + 1
//
// 【复杂度分析】
// 相比字符串拼接与正则消除，64 位位运算大幅降低了状态拷贝、去重与连锁消除的常数开销。
// ============================================================================
// clang-format on

class Solution {
    public int findMinStep(String board, String hand) {
        final Zuma zuma = Zuma.create(board, hand);
        final HashSet<Long> visited = new HashSet<>();
        final ArrayList<Zuma> init = new ArrayList<>();

        // 记录初始编码桌面到已访问集合，开始第 0 层 BFS
        visited.add(zuma.board());
        init.add(zuma);
        return bfs(init, 0, visited);
    }

    private int bfs(ArrayList<Zuma> curr, int k, HashSet<Long> visited) {
        if (curr.isEmpty()) {
            return -1;
        }

        final ArrayList<Zuma> next = new ArrayList<>();

        for (Zuma zuma : curr) {
            // 逐层扩展当前队列状态，返回 null 表示已清空桌面并立即返回步数
            ArrayList<Zuma> neib = zuma.getNextLevel(k, visited);
            if (neib == null) {
                return k + 1;
            }

            next.addAll(neib);
        }
        return bfs(next, k + 1, visited);
    }
}

record Zuma(long board, long hand) {
    public static Zuma create(String boardStr, String handStr) {
        return new Zuma(Zuma.encode(boardStr, false), Zuma.encode(handStr, true));
    }

    public ArrayList<Zuma> getNextLevel(int depth, HashSet<Long> visited) {
        final ArrayList<Zuma> next = new ArrayList<>();
        final ArrayList<long[]> handList = this.buildHandList();
        final long[] boardList = new long[32];
        final int size = this.buildBoardList(boardList);

        for (long[] pair : handList) {
            for (int i = 0; i < size; ++i) {
                final long rawBoard = pruningCheck(boardList[i], pair[0], i * 3, depth);
                if (rawBoard == -1) {
                    continue;
                }

                final long nextBoard = updateBoard(rawBoard);
                if (nextBoard == 0) {
                    return null;
                }

                if (pair[1] == 0 || visited.contains(nextBoard)) {
                    continue;
                }

                visited.add(nextBoard);
                next.add(new Zuma(nextBoard, pair[1]));
            }
        }
        return next;
    }

    private long pruningCheck(long insBoard, long ball, int pos, int depth) {
        final long L = (insBoard >> (pos + 3)) & 0x7;
        final long R = (insBoard >> (pos - 3)) & 0x7;

        // 剪枝规则：首层允许插在同色球旁或两同色球中间，深层仅插在同色球旁
        if (depth == 0 && (ball != R) && (L != R) || depth > 0 && (ball != R)) {
            return -1;
        }
        return insBoard | (ball << pos);
    }

    private long updateBoard(long board) {
        long stack = 0;

        for (int i = 0; i < 64; i += 3) {
            final long curr = (board >> i) & 0x7;
            final long top = (stack) &0x7;

            // pop (if possible)
            // 位编码栈模拟：栈顶出现连续 3 颗以上同色球且与当前球异色时触发弹栈消除
            if ((top > 0) && (curr != top) && (stack & 0x3F) == ((stack >> 3) & 0x3F)) {
                stack >>= 9;
                if ((stack & 0x7) == top) stack >>= 3;
            }

            if (curr == 0) {
                // done
                break;
            }
            // push and continue
            stack = (stack << 3) | curr;
        }
        return stack;
    }

    private ArrayList<long[]> buildHandList() {
        final ArrayList<long[]> handList = new ArrayList<>();
        long prevBall = 0;
        long ballMask = 0;

        for (int i = 0; i < 16; i += 3) {
            final long currBall = (this.hand >> i) & 0x7;
            if (currBall == 0) {
                break;
            }

            if (currBall != prevBall) {
                // 手球已排序，跳过相邻同色球以实现颜色去重
                prevBall = currBall;
                handList.add(
                    new long[] {currBall, ((this.hand >> 3) & ~ballMask) | (this.hand & ballMask)});
            }
            ballMask = (ballMask << 3) | 0x7;
        }
        return handList;
    }

    private int buildBoardList(long[] buffer) {
        int ptr = 0;
        long ballMask = 0x7;
        long insBoard = this.board << 3;
        buffer[ptr++] = insBoard;

        while (true) {
            // 通过移位掩码逐一构造将新球插入各个缝隙后的预留空位桌面
            final long currBall = this.board & ballMask;
            if (currBall == 0) {
                break;
            }

            ballMask <<= 3;
            insBoard = (insBoard | currBall) & ~ballMask;
            buffer[ptr++] = insBoard;
        }
        return ptr;
    }

    private static long encode(String stateStr, boolean sortFlag) {
        final char[] stateChars = stateStr.toCharArray();
        if (sortFlag) {
            Arrays.sort(stateChars);
        }

        long stateBits = 0;
        for (char ch : stateChars) {
            stateBits = (stateBits << 3) | Zuma.encode(ch);
        }
        return stateBits;
    }

    private static long encode(char ch) {
        return switch (ch) {
            case 'R' -> 0x1;
            case 'G' -> 0x2;
            case 'B' -> 0x3;
            case 'W' -> 0x4;
            case 'Y' -> 0x5;
            case ' ' -> 0x0;
            default  ->
                throw new IllegalArgumentException("Invalid char: " + ch);
        };
    }
}
