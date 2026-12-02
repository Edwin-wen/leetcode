// ============================================================================
// 2590. 设计一个待办事项清单 - 方法一：哈希表 + 有序集合
//
// 【算法思路】
// 1. 用自增变量维护全局唯一任务 ID，用哈希表按 userId 隔离每个用户的任务集合，并在集合内按截止日期 dueDate 升序维护任务。
// 2. addTask 将新任务插入对应用户的有序集合；getAllTasks 与 getTasksForTag 顺序遍历该用户的有序集合，过滤掉已完成（及不含目标标签）的任务。
// 3. completeTask 在对应用户的任务集合中查找目标 taskId 并将其标记为已完成。
//
// 【图示推演】
// addTask(1, 「Task1」, 50, []) -> id=1, user1: [(50, Task1, 未完成)]
// addTask(1, 「Task2」, 30, [「P1」]) -> id=2, user1: [(30, Task2), (50, Task1)]
// getAllTasks(1) -> 按 dueDate 升序返回 [「Task2」, 「Task1」]
// completeTask(1, 2) -> Task2 标记完成，再查返回 [「Task1」]
//
// 【复杂度分析】
// 时间复杂度：addTask 为 O(log n)，其余操作为 O(n)；空间复杂度：O(n)。
//
// 【语言实现说明】
// Rust 实现使用 HashMap<i32, Vec<Task>> 存储每个用户的任务，查询时按 due_date 排序，完成任务时直接通过 retain 删除。
// ============================================================================

use std::collections::{HashMap, HashSet};

#[derive(Clone)]
struct Task {
    task_id: i32,
    description: String,
    tags: HashSet<String>,
    due_date: i32,
}

struct TodoList {
    /// The global task id
    id: i32,
    /// The mapping from `user_id` to `task`
    // 按用户 ID 映射到任务列表
    user_map: HashMap<i32, Vec<Task>>,
}

impl TodoList {
    fn new() -> Self {
        Self {
            id: 1,
            user_map: HashMap::new(),
        }
    }

    fn add_task(
        &mut self,
        user_id: i32,
        task_description: String,
        due_date: i32,
        tags: Vec<String>,
    ) -> i32 {
        if self.user_map.contains_key(&user_id) {
            // Just add the task
            self.user_map.get_mut(&user_id).unwrap().push(Task {
                task_id: self.id,
                description: task_description,
                tags: tags.into_iter().collect::<HashSet<String>>(),
                due_date,
            });
            // Increase the global id
            self.id += 1;
            return self.id - 1;
        }
        // Otherwise, create a new user
        self.user_map.insert(
            user_id,
            vec![Task {
                task_id: self.id,
                description: task_description,
                tags: tags.into_iter().collect::<HashSet<String>>(),
                due_date,
            }],
        );
        self.id += 1;
        self.id - 1
    }

    fn get_all_tasks(&self, user_id: i32) -> Vec<String> {
        if !self.user_map.contains_key(&user_id) || self.user_map.get(&user_id).unwrap().is_empty()
        {
            return vec![];
        }
        // Get the task vector
        let mut ret_vec = (*self.user_map.get(&user_id).unwrap()).clone();
        // Sort by due date
        // 查询时按截止日期升序排序
        ret_vec.sort_by(|lhs, rhs| lhs.due_date.cmp(&rhs.due_date));
        // Return the description vector
        ret_vec.into_iter().map(|x| x.description).collect()
    }

    fn get_tasks_for_tag(&self, user_id: i32, tag: String) -> Vec<String> {
        if !self.user_map.contains_key(&user_id) || self.user_map.get(&user_id).unwrap().is_empty()
        {
            return vec![];
        }
        // Get the task vector
        let mut ret_vec = (*self.user_map.get(&user_id).unwrap()).clone();
        // Sort by due date
        ret_vec.sort_by(|lhs, rhs| lhs.due_date.cmp(&rhs.due_date));
        // Return the description vector
        ret_vec
            .into_iter()
            // 过滤出包含目标标签的任务
            .filter(|x| x.tags.contains(&tag))
            .map(|x| x.description)
            .collect()
    }

    fn complete_task(&mut self, user_id: i32, task_id: i32) {
        if !self.user_map.contains_key(&user_id) || self.user_map.get(&user_id).unwrap().is_empty()
        {
            return;
        }
        self.user_map
            .get_mut(&user_id)
            .unwrap()
            // 通过 retain 直接移除已完成的任务
            .retain(|x| (*x).task_id != task_id);
    }
}
