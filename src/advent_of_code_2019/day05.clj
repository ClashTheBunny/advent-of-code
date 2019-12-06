(ns advent-of-code-2019.day05
  (:require [clojure.string :as s]))

(defn parse-instructions [program]
  (into [] (map read-string (s/split program #","))))

#_(defn generic-opcode [program instruction-position input-number ]
  (assoc program (mode3 program (+ instruction-position input-number 1))
    (apply
      instruction-fn
      (map
        #(get program ((nth mode %) program (+ instruction-position 1 %)))
        (range input-number)))))

(def instructions
  {1 [+ 2 1]
   2 [* 2 1]
   3 [assoc 0 1]
   4 [println 1 0]
   99 :halt})

(defn opcode-fn [opcode]
  (first (instructions opcode)))

; "0" is position mode  - ADDRESS
; "1" is immediate mode - USE THAT VALUE

(defn mode-fn [mode]
  (if (= "0" mode)
    get
    (fn [x y] y)))

(defn opcode [instruction]
  (read-string (clojure.string/join (drop 3 instruction))))

(defn parse-instruction [inst]
  (s/split (format "%05d" inst) #""))

(defn execute-instruction [program instruction-position input]
  (let [instruction (parse-instruction (get program instruction-position))
        mode3 (mode-fn (nth instruction 0))
        mode2 (mode-fn (nth instruction 1))
        mode1 (mode-fn (nth instruction 2))
        mode  [mode1 mode2 mode3]
        opcode (opcode instruction)
        instruction-fn (nth (instructions opcode) 0)
        input-number   (nth (instructions opcode) 1)
        output-number  (nth (instructions opcode) 2)]
    (if (= 99 opcode)
      program
      (if (= 0 output-number)
        (do
          (instruction-fn (mode1 program (first (take input-number (drop (inc instruction-position) program)))))
          program)
        (if (= 3 opcode)
          (assoc program (get program (+ instruction-position input-number 1)) input)
          (assoc program (mode3 program (+ instruction-position input-number 1))
                 (apply
                  instruction-fn
                  (map
                   #(get program ((nth mode %) program (+ instruction-position 1 %)))
                   (range input-number)))))))))

(comment
  (def program [1002,4,3,4,33])
  (def instruction-position 0)
  (def input-number 2)
  (def mode [get (fn [x y] y) get])
  (nth mode 0)
  )

(defn answer1 [program instruction-position input]
    (recur (execute-instruction program instruction-position input)
           (reduce + (inc instruction-position) (rest (instructions (opcode (parse-instruction (get program instruction-position))))))
           input))
    
(defn answer2 [program goal]
  (loop [x 0
         y 0]
    (if (= goal (first (answer1 program 0 nil)))
      (do
        (println [x y])
        (+ (* 100 x) y))
      (recur (mod (inc x) 100) (+ y (quot x 99))))))