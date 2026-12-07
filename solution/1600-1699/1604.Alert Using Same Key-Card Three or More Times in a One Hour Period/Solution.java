// clang-format off
// ============================================================================
// 1604. 警告一小时内使用相同员工卡大于等于三次的人 - 方法一：哈希表 + 排序
//
// 【题目描述】
// 力扣公司的员工都使用员工卡来开办公室的门。每当一个员工使用一次他的员工卡，安保系统会记录下员工的名字和使用时间。如果一个员工在一小时时间内使用员工卡的次数大于等于三次，这个系统会自动发布一个 警告 。
//
// 给你字符串数组 keyName 和 keyTime ，其中 [keyName[i], keyTime[i]] 对应一个人的名字和他在 某一天 内使用员工卡的时间。
//
// 使用时间的格式是 24小时制 ，形如 "HH:MM" ，比方说 "23:51" 和 "09:49" 。
//
// 请你返回去重后的收到系统警告的员工名字，将它们按 字典序升序 排序后返回。
//
// 请注意 "10:00" - "11:00" 视为一个小时时间范围内，而 "22:51" - "23:52" 不被视为一小时时间范围内。
//
// 示例 1：
//
// 输入：keyName = ["daniel","daniel","daniel","luis","luis","luis","luis"], keyTime = ["10:00","10:40","11:00","09:00","11:00","13:00","15:00"]
// 输出：["daniel"]
// 解释："daniel" 在一小时内使用了 3 次员工卡（"10:00"，"10:40"，"11:00"）。
//
// 示例 2：
//
// 输入：keyName = ["alice","alice","alice","bob","bob","bob","bob"], keyTime = ["12:01","12:00","18:00","21:00","21:20","21:30","23:00"]
// 输出：["bob"]
// 解释："bob" 在一小时内使用了 3 次员工卡（"21:00"，"21:20"，"21:30"）。
//
// 提示：
//
// - 1 <= keyName.length, keyTime.length <= 10^5
//
// - keyName.length == keyTime.length
//
// - keyTime 格式为 "HH:MM" 。
//
// - 保证 [keyName[i], keyTime[i]] 形成的二元对 互不相同 。
//
// - 1 <= keyName[i].length <= 10
//
// - keyName[i] 只包含小写英文字母。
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