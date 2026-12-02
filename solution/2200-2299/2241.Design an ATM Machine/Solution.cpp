// clang-format off
// ============================================================================
// 2241. 设计一个 ATM 机器 - 方法一：贪心模拟
// 【算法思路】
// ATM 机共有 5 种固定面额 d = [20, 50, 100, 200, 500]，用数组 cnt 维护每种面额当前的库存张数。
// 存款 deposit 直接将对应面额的张数累加到 cnt 中。
// 取款 withdraw 严格按照题目要求从大面额到小面额贪心尝试：对第 i 种面额最多取 min(floor(amount / d[i]), cnt[i]) 张并扣减 amount；若全部尝试完后 amount > 0，说明无法凑齐，直接返回 [-1] 且不修改库存，否则才真正从 cnt 中扣除。
// 【图示推演】
// 设库存 cnt = [0, 0, 1, 2, 1] (100x1, 200x2, 500x1)，执行 withdraw(600)：
//   面额 500: min(600/500, 1) = 1 张 -> 余 100
//   面额 200: min(100/200, 2) = 0 张 -> 余 100
//   面额 100: min(100/100, 1) = 1 张 -> 余 0
// amount == 0，扣减库存为 [0, 0, 0, 2, 0]，返回 [0, 0, 1, 0, 1]。
// 【复杂度分析】
// 时间复杂度：deposit 和 withdraw 均为 O(1)，面额种类数固定为 5。
// 空间复杂度：O(1)，仅维护长度为 5 的库存数组。
// ============================================================================
// clang-format on

class ATM {
public:
    ATM() {
    }

    void deposit(vector<int> banknotesCount) {
        for (int i = 0; i < banknotesCount.size(); ++i) {
            // 存款：按面额累加各钞票库存数量
            cnt[i] += banknotesCount[i];
        }
    }

    vector<int> withdraw(int amount) {
        vector<int> ans(m);
        for (int i = m - 1; ~i; --i) {
            // 从大到小贪心计算每种面额最多可取出的张数
            ans[i] = min(1ll * amount / d[i], cnt[i]);
            amount -= ans[i] * d[i];
        }
        // 若仍有剩余金额未凑齐，则本次取款失败且不修改库存
        if (amount > 0) {
            return {-1};
        }
        for (int i = 0; i < m; ++i) {
            // 确认可全额取出后，正式从库存中扣除对应张数
            cnt[i] -= ans[i];
        }
        return ans;
    }

private:
    static constexpr int d[5] = {20, 50, 100, 200, 500};
    static constexpr int m = size(d);
    long long cnt[m] = {0};
};

/**
 * Your ATM object will be instantiated and called as such:
 * ATM* obj = new ATM();
 * obj->deposit(banknotesCount);
 * vector<int> param_2 = obj->withdraw(amount);
 */
