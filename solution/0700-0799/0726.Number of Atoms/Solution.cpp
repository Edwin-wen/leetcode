// clang-format off
// ============================================================================
// 726. 原子的数量 - 方法一：逆序扫描 + 栈维护括号倍数
//
// 【算法思路】
// 由于下标系数总是写在原子或右括号右侧，采用从右向左逆序扫描可以直接在进入括号前获知外层倍数。
// 遇到数字时解析完整整数 freq；遇到右括号「)」时将当前 multiplier 压栈并乘以 max(freq, 1)，清零 freq。
// 遇到左括号「(」时弹栈恢复外层倍数；遇到小写或大写字母时拼出完整原子名，将 max(freq, 1) * multiplier 计入哈希表。
// 最后提取所有原子名按字典序排序，输出原子名及大于 1 的计数。
//
// 【图示推演】
// formula = 「Mg(OH)2」, 初始 multiplier = 1, freq = 0, stk = []
// i=6 「2」 -> freq = 2
// i=5 「)」 -> stk.push(1), multiplier = 1*2 = 2, freq = 0
// i=4 「H」 -> cnt[H] += 1*2 = 2;  i=3 「O」 -> cnt[O] += 1*2 = 2
// i=2 「(」 -> multiplier = stk.pop() = 1
// i=1..0 「Mg」 -> cnt[Mg] += 1*1 = 1 -> 排序输出 「H2MgO2」
//
// 【复杂度分析】
// 时间复杂度 O(n + k log k)，空间复杂度 O(n)，其中 n 为化学式长度，k 为不同原子种类数。
// ============================================================================
// clang-format on

class Solution {
public:
    string countOfAtoms(string formula) {
        unordered_map<string, int> cnt;
        vector<int> stk;
        int multiplier = 1, freq = 0;
        for (int i = formula.size() - 1; i >= 0; --i) {
            if (formula[i] >= 'a' && formula[i] <= 'z') {
                // 遇小写字母说明是双字母或多字母原子后缀，向左回溯到首字母
                int end = i--;
                while (i >= 0 && formula[i] >= 'a' && formula[i] <= 'z') {
                    --i;
                }
                // 截取完整原子名并按当前倍数累加原子个数
                cnt[formula.substr(i, end - i + 1)] += max(freq, 1) * multiplier;
                freq = 0;
            } else if (formula[i] >= 'A' && formula[i] <= 'Z') {
                cnt[string(1, formula[i])] += max(freq, 1) * multiplier;
                freq = 0;
            } else if (formula[i] >= '0' && formula[i] <= '9') {
                // 逆序拼出连续数字对应的完整下标数值 freq
                freq = formula[i] - '0';
                int p = 10;
                while (i - 1 >= 0 && formula[i - 1] >= '0' && formula[i - 1] <= '9') {
                    freq += p * (formula[--i] - '0');
                    p *= 10;
                }
            } else if (formula[i] == ')') {
                // 进入右括号内层：保存外层倍数并乘入括号后缀系数
                stk.push_back(multiplier);
                multiplier *= max(freq, 1);
                freq = 0;
            } else {
                // 离开左括号：弹出并恢复进入该层前的外层倍数
                multiplier = stk.back();
                stk.pop_back();
            }
        }
        vector<string> keys;
        for (auto& [k, _] : cnt) {
            keys.push_back(k);
        }
        sort(keys.begin(), keys.end());
        string ans;
        for (auto& key : keys) {
            ans += key;
            if (cnt[key] > 1) {
                ans += to_string(cnt[key]);
            }
        }
        return ans;
    }
};
