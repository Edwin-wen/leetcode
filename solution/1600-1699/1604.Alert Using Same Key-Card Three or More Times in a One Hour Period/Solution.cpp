// clang-format off
// ============================================================================
// 1604. 警告一小时内使用相同员工卡大于等于三次的人 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 将所有打卡时间 「HH:MM」 统一转换为距离当日 00:00 的分钟数 HH * 60 + MM，并用哈希表 d 按员工姓名聚合其所有打卡分钟数。
// 对于每位员工，若其打卡次数大于 2，则将其打卡时间升序排序。一小时内打卡至少三次等价于排序后存在下标 i 满足 ts[i + 2] - ts[i] <= 60。
// 一旦命中条件即将该员工姓名加入答案并跳出内层循环；最后将所有触发警告的员工姓名按字典序升序排序返回。
//
// 【图示推演】
// 以 daniel: [「10:00」, 「10:40」, 「11:00」] 为例：
//   转换为分钟数: [600, 640, 660]（已升序）
//   检查窗口 [i, i+2]: ts[2] - ts[0] = 660 - 600 = 60 <= 60 -> 触发警告
//   将 「daniel」 加入答案列表，最终按字典序排序返回。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为打卡记录总数，主要耗时在对各员工打卡时间及结果姓名的排序。
// 空间复杂度：O(n)，哈希表存储所有员工的打卡时间记录。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<string> alertNames(vector<string>& keyName, vector<string>& keyTime) {
        unordered_map<string, vector<int>> d;
        for (int i = 0; i < keyName.size(); ++i) {
            auto name = keyName[i];
            auto time = keyTime[i];
            int a, b;
            sscanf(time.c_str(), "%d:%d", &a, &b);
            // 将 HH:MM 转换为当天总分钟数并按员工姓名归类
            int t = a * 60 + b;
            d[name].emplace_back(t);
        }
        vector<string> ans;
        for (auto& [name, ts] : d) {
            int n = ts.size();
            if (n > 2) {
                // 对打卡次数超过 2 次的员工按时间升序排序
                sort(ts.begin(), ts.end());
                for (int i = 0; i < n - 2; ++i) {
                    // 检查连续 3 次打卡的时间跨度是否在 60 分钟内
                    if (ts[i + 2] - ts[i] <= 60) {
                        ans.emplace_back(name);
                        break;
                    }
                }
            }
        }
        sort(ans.begin(), ans.end());
        return ans;
    }
};