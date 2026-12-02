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
    public List<String> alertNames(String[] keyName, String[] keyTime) {
        Map<String, List<Integer>> d = new HashMap<>();
        for (int i = 0; i < keyName.length; ++i) {
            String name = keyName[i];
            String time = keyTime[i];
            int t
                // 将时间字符串转为总分钟数并按姓名分组
                = Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3));
            d.computeIfAbsent(name, k -> new ArrayList<>()).add(t);
        }
        List<String> ans = new ArrayList<>();
        for (var e : d.entrySet()) {
            var ts = e.getValue();
            int n = ts.size();
            if (n > 2) {
                // 对员工打卡时间升序排序
                Collections.sort(ts);
                for (int i = 0; i < n - 2; ++i) {
                    // 判断连续三次打卡间隔是否小于等于 60 分钟
                    if (ts.get(i + 2) - ts.get(i) <= 60) {
                        ans.add(e.getKey());
                        break;
                    }
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}