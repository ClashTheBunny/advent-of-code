(ns advent-of-code-2019.core-test
  (:require [clojure.test :refer :all]
            [clojure.string :as s]
            [clojure.core.reducers :as r]
            ;; [advent-of-code-2019.day01 :as day01]
            [advent-of-code-2019.day02 :as day02]))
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

; (deftest advent01
;   (testing "sum"
;     (is (= 2 (day01/answer1 "12")))
;     (is (= 2 (day01/answer1 "14")))
;     (is (= 3302760 (day01/answer1 (slurp "resources/2019/day01.txt")))))
;   (testing "sum-sum"
;     (is (= 2 (day01/answer2 "14")))
;     (is (= 966 (day01/answer2 "1969")))
;     (is (= 50346 (day01/answer2 "100756")))
;     (is (= 4951265 (day01/answer2 (slurp "resources/2019/day01.txt"))))))

(def advent02-day02-answer
  [4090701 12 2 2 1 1 2 3 1 3 4 3 1 5 0 3 2 13 1 60 1 19 10 64 2 10 23 256 1 27 6 258 1 13 31 263 1 13 35 268 1 39 10 272 2 43 13 1360 1 47 9 1363 2 51 13 6815 1 5 55 6816 2 59 9 20448 1 13 63 20453 2 13 67 102265 1 71 5 102266 2 75 13 511330 1 79 6 511332 1 83 5 511333 2 87 6 1022666 1 5 91 1022667 1 95 13 1022672 2 99 6 2045344 1 5 103 2045345 1 107 9 2045348 2 6 111 4090696 1 5 115 4090697 1 119 2 4090699 1 6 123 0 99 2 14 0 0])

(deftest advent02
  (testing "sum"
    (is (= [3500 9 10 70 2 3 11 0 99 30 40 50] (day02/answer1 (day02/parse-instructions "1,9,10,3,2,3,11,0,99,30,40,50") 0)))
    (is (= [2,0,0,0,99] (day02/answer1 (day02/parse-instructions "1,0,0,0,99") 0)))
    (is (= [2,3,0,6,99] (day02/answer1 (day02/parse-instructions "2,3,0,3,99") 0)))
    (is (= [2,4,4,5,99,9801] (day02/answer1 (day02/parse-instructions "2,4,4,5,99,0") 0)))
    (is (= [30,1,1,4,2,5,6,0,99] (day02/answer1 (day02/parse-instructions "1,1,1,4,99,5,6,0,99") 0)))
    (is (= advent02-day02-answer (day02/answer1 (day02/alter-instruction (day02/parse-instructions (slurp "resources/2019/day02.txt")) 12 2) 0))))
  (testing "sum-sum"
    (is (= 1202 (day02/answer2 (day02/parse-instructions (slurp "resources/2019/day02.txt")) 4090701)))
    (is (= 1202 (day02/answer2 (day02/parse-instructions (slurp "resources/2019/day02.txt")) 19690720)))))
  ;   (is (= 966 (day01/answer2 "1969")))
  ;   (is (= 50346 (day01/answer2 "100756")))
  ;   (is (= 4951265 (day01/answer2 (slurp "resources/2019/day01.txt"))))))
(comment
 (do
  (require '[clojure.tools.namespace.repl])
  (require '[clojure.test :refer [run-tests]] :reload-all)
  (require '[advent-of-code-2019.core-test]) 
  (do 
    (clojure.tools.namespace.repl/refresh)
    (run-tests 'advent-of-code-2019.core-test))
 )
  
  )
