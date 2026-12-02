// clang-format off
// ============================================================================
// 1600. 王位继承顺序 - 方法二：显式栈前序遍历
//
// 【算法思路】
// 与方法一相同，王位继承顺序对应多叉树的前序遍历，用哈希表 g 记录子女列表、集合 dead 标记去世成员。
// 当家族树退化为极长的单链时，递归 DFS 可能导致栈溢出。改用显式栈 stk 模拟前序遍历：初始将国王压栈，每次弹出栈顶 x，若 x 未去世则加入答案。
// 随后将 x 的子女列表按逆序压入栈中，保证最年长的孩子位于栈顶并优先被弹出访问。
//
// 【图示推演】
// 假设家族树：king -> [Alice, Bob]，Alice -> [Jack]，Alice 已去世：
//   初始栈: [king]
//   弹出 king -> 输出 king，逆序压入 Bob, Alice -> 栈: [Bob, Alice]
//   弹出 Alice -> 已去世跳过，压入 Jack -> 栈: [Bob, Jack]
//   弹出 Jack -> 输出 Jack -> 栈: [Bob]
//   弹出 Bob -> 输出 Bob -> 栈空，结果: [「king」, 「Jack」, 「Bob」]。
//
// 【复杂度分析】
// 时间复杂度：birth 和 death 均为 O(1)；getInheritanceOrder 为 O(n)，n 为家族总人数。
// 空间复杂度：O(n)，用于存储树结构、死亡集合及显式遍历栈。
// ============================================================================
// clang-format on

class ThroneInheritance {
public:
    ThroneInheritance(string kingName) {
        king = kingName;
    }

    void birth(string parentName, string childName) {
        g[parentName].emplace_back(childName);
    }

    void death(string name) {
        dead.insert(name);
    }

    vector<string> getInheritanceOrder() {
        vector<string> ans;
        // 使用显式栈从国王开始迭代前序遍历
        vector<string> stk{king};
        while (!stk.empty()) {
            string x = stk.back();
            stk.pop_back();
            // 弹出节点仍在世则写入继承顺序
            if (!dead.contains(x)) {
                ans.emplace_back(x);
            }
            auto it = g.find(x);
            if (it == g.end()) {
                continue;
            }
            auto& children = it->second;
            // 逆序将子女压栈，确保年长孩子优先出栈
            for (int i = (int) children.size() - 1; i >= 0; --i) {
                stk.push_back(children[i]);
            }
        }
        return ans;
    }

private:
    string king;
    unordered_set<string> dead;
    unordered_map<string, vector<string>> g;
};

/**
 * Your ThroneInheritance object will be instantiated and called as such:
 * ThroneInheritance* obj = new ThroneInheritance(kingName);
 * obj->birth(parentName,childName);
 * obj->death(name);
 * vector<string> param_3 = obj->getInheritanceOrder();
 */
