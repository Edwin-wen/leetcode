// clang-format off
// ============================================================================
// 1361. 验证二叉树 - 方法二：入度统计 + BFS
// 【算法思路】
// 先统计所有节点的入度，找到入度为 0 的节点作为根节点；若不存在入度为 0 的节点则必有环，返回 false。
// 从根节点出发进行 BFS，用集合 vis 记录已访问节点；若遇到已访问的子节点说明存在多父或环，返回 false；遍历结束后检查访问总数是否等于 n。
// 【图示推演】
// n=4, left=[1,-1,3,-1], right=[2,-1,-1,-1]
// 入度: indeg=[0, 1, 1, 1] -> 唯一入度 0 节点 root=0
// BFS: 0 -> 访问 1, 2 -> 2 访问 3 -> |vis|=4 == n，返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
// ============================================================================
// clang-format on

class Solution {
public:
    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        vector<int> indeg(n, 0);
        for (int c : leftChild) {
            if (c != -1) {
                // 统计每个节点的入度
                indeg[c]++;
            }
        }
        for (int c : rightChild) {
            if (c != -1) {
                indeg[c]++;
            }
        }

        int root = -1;
        for (int i = 0; i < n; i++) {
            // 寻找入度为 0 的根节点
            if (indeg[i] == 0) {
                root = i;
                break;
            }
        }
        if (root == -1) {
            return false;
        }

        queue<int> q;
        unordered_set<int> vis;

        q.push(root);
        vis.insert(root);

        while (!q.empty()) {
            int i = q.front();
            q.pop();

            int j = leftChild[i];
            if (j != -1) {
                // BFS 过程中再次遇到已访问节点说明有环或多父
                if (vis.count(j)) {
                    return false;
                }
                vis.insert(j);
                q.push(j);
            }

            j = rightChild[i];
            if (j != -1) {
                if (vis.count(j)) {
                    return false;
                }
                vis.insert(j);
                q.push(j);
            }
        }

        return vis.size() == n;
    }
};