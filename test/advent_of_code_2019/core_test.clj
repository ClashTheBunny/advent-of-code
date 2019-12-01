(ns advent-of-code-2019.core-test
  (:require [clojure.test :refer :all]
            [clojure.string :as s]
            [clojure.core.reducers :as r]
            [advent-of-code-2019.day01 :as day01]))
            ;; [advent-of-code-2019.day02 :as day02]
            ;; [advent-of-code-2019.day03 :as day03]
            ;; [advent-of-code-2019.day04 :as day04]
            ;; [advent-of-code-2019.day05 :as day05]
            ;; [advent-of-code-2019.day06 :as day06]
            ;; [advent-of-code-2019.day07 :as day07]
            ;; [advent-of-code-2019.day08 :as day08]
            ;; [advent-of-code-2019.day09 :as day09]
            ;; [advent-of-code-2019.day10 :as day10]
            ;; [advent-of-code-2019.day11 :as day11]
            ;; [advent-of-code-2019.day12 :as day12]
            ;; [advent-of-code-2019.day13 :as day13]
            ;; [advent-of-code-2019.day14 :as day14]
            ;; [advent-of-code-2019.day15 :as day15]
            ;; [advent-of-code-2019.day16 :as day16]
            ;; [advent-of-code-2019.day17 :as day17]
            ;; [advent-of-code-2019.day18 :as day18]
            ;; [advent-of-code-2019.day19 :as day19]
            ;; [advent-of-code-2019.day20 :as day20]
            ;; [advent-of-code-2019.day21 :as day21]
            ;; [advent-of-code-2019.day25 :as day25]))

(deftest advent01
  (testing "sum"
    (is (= 2 (day01/sum-fuel (map day01/determine-fuel (day01/parse-masses "12"))))) 
    (is (= 2 (day01/sum-fuel (map day01/determine-fuel (day01/parse-masses "14"))))) 
    (is (= 3302760 (day01/sum-fuel (map day01/determine-fuel (day01/parse-masses (slurp "resources/2019/day01.txt")))))))
  (testing "sum-sum"
    (is (= 2 (day01/sum-fuel (map #(day01/determine-fuel-fuel % 0) (day01/parse-masses "14"))))) 
    (is (= 966 (day01/sum-fuel (map #(day01/determine-fuel-fuel % 0) (day01/parse-masses "1969"))))) 
    (is (= 50346 (day01/sum-fuel (map #(day01/determine-fuel-fuel % 0) (day01/parse-masses "100756")))))
    (is (= 4951265 (day01/sum-fuel (map #(day01/determine-fuel-fuel % 0) (day01/parse-masses (slurp "resources/2019/day01.txt"))))))))

(comment

  (require '[clojure.tools.namespace.repl])
  (require '[clojure.test :refer [run-tests]] :reload-all)
  (require '[advent-of-code-2019.core-test]) 
  (clojure.tools.namespace.repl/refresh)
  (run-tests 'advent-of-code-2019.core-test))