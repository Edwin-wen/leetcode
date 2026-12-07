// clang-format off
// ============================================================================
// 655. 输出二叉树 - 方法二：两次 BFS（层序求高 + 层序填表）
//
// 【题目描述】
// 给你一棵二叉树的根节点 root ，请你构造一个下标从 0 开始、大小为 m x n 的字符串矩阵 res ，用以表示树的 格式化布局 。构造此格式化布局矩阵需要遵循以下规则：
//
// - 树的 高度 为 height ，矩阵的行数 m 应该等于 height + 1 。
//
// - 矩阵的列数 n 应该等于 2^height+1 - 1 。
//
// - 根节点 需要放置在 顶行 的 正中间 ，对应位置为 res[0][(n-1)/2] 。
//
// - 对于放置在矩阵中的每个节点，设对应位置为 res[r][c] ，将其左子节点放置在 res[r+1][c-2^height-r-1] ，右子节点放置在 res[r+1][c+2^height-r-1] 。
//
// - 继续这一过程，直到树中的所有节点都妥善放置。
//
// - 任意空单元格都应该包含空字符串 "" 。
//
// 返回构造得到的矩阵 res 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,2]
// 输出：
// [["","1",""],
// ["2","",""]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,null,4]
// 输出：
// [["","","","1","","",""],
// ["","2","","","","3",""],
// ["","","4","","","",""]]
//
// 提示：
//
// - 树中节点数在范围 [1, 2^10] 内
//
// - -99 <= Node.val <= 99
//
// - 树的深度在范围 [1, 10] 内
//
// 【算法思路】
// 把方法一中的两次递归 DFS 改写为两次迭代层序 BFS：
// 第一次 BFS 按层遍历二叉树，每完整扩展一层就将高度 h 加 1（初始 h = -1，遍历完根所在层后变为 0），从而求出树高 h 并创建 (h + 1) x (2^(h + 1) - 1) 的结果矩阵。
// 第二次 BFS 在队列中维护三元组 (node, r, c)，初始将 (root, 0, (n - 1) / 2) 入队；每次出队填写矩阵位置 [r][c]，再把非空左右子节点按列偏移量 2^(h - r - 1) 推入队列。
//
// 【图示推演】
// 示例：root = [1, 2]，首次 BFS 经历 2 层 -> h = 1 -> m = 2, n = 3
// 二次 BFS 初始队列：[(1, r=0, c=1)]
// 出队 (1, 0, 1): 填 ans[0][1]='1'，偏移 2^(1-0-1)=1，左子入队 (2, 1, 0)
// 出队 (2, 1, 0): 填 ans[1][0]='2'，得到 [['','1',''], ['2','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，受限于输出矩阵的总单元格数量。
// - 空间复杂度：O(2^h)（树节点队列宽度上界；不计返回矩阵时，队列最多容纳一层的节点）。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<String>> printTree(TreeNode root) {
        int h = height(root);
        int m = h + 1, n = (1 << (h + 1)) - 1;
        String[][] res = new String[m][n];
        for (int i = 0; i < m; ++i) {
            Arrays.fill(res[i], "");
        }
        // 队列存储节点及对应的矩阵行、列下标
        Deque<Tuple> q = new ArrayDeque<>();
        q.offer(new Tuple(root, 0, (n - 1) / 2));
        while (!q.isEmpty()) {
            Tuple p = q.pollFirst();
            root = p.node;
            int r = p.r, c = p.c;
            // 填入节点值，并按 1 << (h - r - 1) 偏移量把子节点入队
            res[r][c] = String.valueOf(root.val);
            if (root.left != null) {
                q.offer(new Tuple(root.left, r + 1, c - (1 << (h - r - 1))));
            }
            if (root.right != null) {
                q.offer(new Tuple(root.right, r + 1, c + (1 << (h - r - 1))));
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for (String[] t : res) {
            ans.add(Arrays.asList(t));
        }
        return ans;
    }

    // 借助层序 BFS 计算树高 h（初始设为 -1）
    private int height(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        int h = -1;
        while (!q.isEmpty()) {
            ++h;
            for (int n = q.size(); n > 0; --n) {
                root = q.pollFirst();
                if (root.left != null) {
                    q.offer(root.left);
                }
                if (root.right != null) {
                    q.offer(root.right);
                }
            }
        }
        return h;
    }
}

class Tuple {
    TreeNode node;
    int r;
    int c;

    public Tuple(TreeNode node, int r, int c) {
        this.node = node;
        this.r = r;
        this.c = c;
    }
}