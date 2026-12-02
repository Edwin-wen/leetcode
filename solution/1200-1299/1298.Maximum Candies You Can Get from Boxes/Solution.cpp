// clang-format off
// ============================================================================
// 1298. 你能从盒子里获得的最大糖果数 - 方法一：BFS + 哈希集合
// 【算法思路】
// 打开一个盒子需要同时满足两个条件：已经拥有该盒子（在 has 集合中）且该盒子处于开启状态（status 为 1）。
// 使用队列 q 存放当前可打开的盒子，took 集合记录已处理过的盒子防止重复计入；每次出队一个盒子时，用其中的钥匙解锁关闭的盒子，并将内含盒子加入 has，若满足条件则立即入队并累加糖果。
// 【图示推演】
// 示例: status=[1,0,1,0], candies=[7,5,4,100], keys=[[],[],[1],[]], contained=[[1,2],[3],[],[]], initial=[0]
// 初始: has={0}, box 0 开启 -> q=[0], took={0}, ans=7
// 弹出 0: 获得内含盒 1(关)、2(开) -> has={0,1,2}; box 2 入队 -> q=[2], took={0,2}, ans=7+4=11
// 弹出 2: 获得钥匙 1 -> status[1]=1 且 1∈has -> box 1 入队 -> q=[1], took={0,2,1}, ans=11+5=16
// 弹出 1: 获得内含盒 3(关) -> has={0,1,2,3}, 无钥匙 -> 队列空，返回 16
// 【复杂度分析】
// 时间复杂度：O(n + E)，每个盒子最多入队一次，每把钥匙与内含盒子边最多遍历一次。
// 空间复杂度：O(n)，队列及哈希集合最多存储 n 个盒子。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxCandies(
        vector<int>& status,
        vector<int>& candies,
        vector<vector<int>>& keys,
        vector<vector<int>>& containedBoxes,
        vector<int>& initialBoxes) {
        queue<int> q;
        unordered_set<int> has, took;
        int ans = 0;

        for (int box : initialBoxes) {
            // 记录初始拥有的盒子，若已开启则直接入队并收集糖果
            has.insert(box);
            if (status[box]) {
                q.push(box);
                took.insert(box);
                ans += candies[box];
            }
        }

        while (!q.empty()) {
            int box = q.front();
            q.pop();

            for (int k : keys[box]) {
                if (!status[k]) {
                    // 用钥匙将关闭盒子状态改为开启，若已拥有且未处理则入队
                    status[k] = 1;
                    if (has.count(k) && !took.count(k)) {
                        q.push(k);
                        took.insert(k);
                        ans += candies[k];
                    }
                }
            }

            for (int b : containedBoxes[box]) {
                // 收集内含盒子，若处于开启状态且未处理则入队并累加糖果
                has.insert(b);
                if (status[b] && !took.count(b)) {
                    q.push(b);
                    took.insert(b);
                    ans += candies[b];
                }
            }
        }

        return ans;
    }
};
