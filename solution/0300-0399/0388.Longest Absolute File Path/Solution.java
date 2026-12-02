// clang-format off
// ============================================================================
// 388. 文件的最长绝对路径 - 方法一：栈模拟目录层级
//
// 【算法思路】
// 输入字符串按 '\n' 分行，每行开头的 '\t' 数量 ident 代表当前目录或文件的深度（0 表示根目录层）。
// 用栈 stk 顺序维护从根目录到当前父目录各层的绝对路径长度：
// 1）统计当前行的制表符个数 ident，随后扫描至换行或串尾，统计本节点名称长度 cur，若包含 '.' 则标记为文件 isFile；
// 2）将栈顶回退到深度 ident：当 stk.size() > ident 时不断弹栈（相当于返回上级目录）；
// 3）若此时栈非空，说明存在父目录，当前路径总长度为 父目录路径长度 + 1 (斜杠 '/') + cur；
// 4）若是目录（!isFile），将 cur 压栈供子项使用；若是文件，则用 cur 更新最长文件绝对路径长度 ans。
//
// 【图示推演】
// 示例 input = 「dir\n\tsubdir1\n\t\tfile1.ext\n\tsubdir2\n\t\tfile2.ext」：
//   「dir」       (ident=0, 目录, len=3)  -> stk=[3]
//   「\tsubdir1」 (ident=1, 目录, len=7)  -> cur=3+1+7=11 -> stk=[3, 11]
//   「\t\tfile1.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21
//   「\tsubdir2」 (ident=1, 目录, len=7)  -> 弹出至 size==1 (stk=[3]) -> cur=3+1+7=11 -> stk=[3, 11]
//   「\t\tfile2.ext」(ident=2, 文件, len=9)-> cur=11+1+9=21 -> ans=21。
//
// 【复杂度分析】
// 时间复杂度：O(n)，字符串每个字符仅扫描一次，栈操作总计 O(n)；空间复杂度：O(n)，栈深度不超过最大目录深度。
// ============================================================================
// clang-format on

class Solution {
    public int lengthLongestPath(String input) {
        int i = 0;
        int n = input.length();
        int ans = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        while (i < n) {
            int ident = 0;
            // 统计制表符数量 ident，即当前条目的树深度
            for (; input.charAt(i) == '\t'; i++) {
                ident++;
            }

            int cur = 0;
            boolean isFile = false;
            // 扫描本行名称长度，遇到 '.' 即认定为文件
            for (; i < n && input.charAt(i) != '\n'; i++) {
                cur++;
                if (input.charAt(i) == '.') {
                    isFile = true;
                }
            }
            i++;

            // popd
            // 弹出多于 ident 层的历史目录路径，回到当前条目的父目录
            while (!stack.isEmpty() && stack.size() > ident) {
                stack.pop();
            }

            // 加上父路径长度以及 1 个斜杠分隔符
            if (stack.size() > 0) {
                cur += stack.peek() + 1;
            }

            // pushd
            // 目录入栈保留，文件则更新全局最长绝对路径 ans
            if (!isFile) {
                stack.push(cur);
                continue;
            }

            ans = Math.max(ans, cur);
        }
        return ans;
    }
}