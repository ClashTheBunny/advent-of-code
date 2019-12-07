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
   4 [identity 1 0]
   5 [identity 2 0]
   6 [identity 2 0]
   7 [assoc 2 0]
   8 [assoc 2 0]
   99 [:halt 0 0]})

(defn opcode-fn [opcode]
  (first (instructions opcode)))

; "0" is position mode  - ADDRESS
; "1" is immediate mode - USE THAT VALUE

(defn mode-fn [mode]
  (if (= "0" mode)
    get
    (fn [x y] y)))

(defn parse-opcode [instruction]
  (read-string (clojure.string/join (drop 3 instruction))))

(defn parse-instruction [inst]
  (s/split (format "%05d" inst) #""))

(defn parse-mode [instruction]
  (reverse (map mode-fn (take 3 instruction))))

(defn next-instruction-position [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)]
    (reduce + (inc instruction-position) (rest (instructions (parse-opcode (parse-instruction (get program instruction-position))))))))

(defn op-output [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)]
  (assoc computer
     :output (instruction-fn ((first mode) program (first (take input-number (drop (inc instruction-position) program)))))
     :instruction-position (next-instruction-position computer))))

(defn op-input [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)]
  (assoc computer
     :program (assoc program (get program (+ instruction-position input-number 1)) input)
     :instruction-position (next-instruction-position computer))))

(defn op-jump-if-true [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)
        inputs (take input-number (drop (inc instruction-position) program))]
  (if (= 0 (first inputs))
    computer
    (assoc computer
      :instruction-position (second inputs)))))

(defn op-jump-if-false [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)
        inputs (take input-number (drop (inc instruction-position) program))]
  (if (not= 0 (first inputs))
    computer
    (assoc computer
      :instruction-position (second inputs)))))

(defn op-store-if-less [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)
        inputs (take input-number (drop (inc instruction-position) program))]
  (if (not= 0 (first inputs))
    computer
    (assoc computer
      :instruction-position (second inputs)))))

(defn execute-instruction [computer]
  (let [program (computer :program)
        instruction-position (computer :instruction-position)
        instruction (parse-instruction (get program instruction-position))
        mode (parse-mode instruction) 
        opcode (parse-opcode instruction)
        input (computer :input)
        output (computer :output)
        [instruction-fn input-number output-number] (instructions opcode)]
   (if (= 99 opcode)
      computer
      (recur
       (case opcode
         6 (op-jump-if-false computer)
         5 (op-jump-if-true computer)
         4 (op-output computer)
         3 (op-input computer)
       {:program (assoc program ((nth mode 2) program (+ instruction-position input-number 1))
                          (apply
                           instruction-fn
                           (map
                            #(get program ((nth mode %) program (+ instruction-position 1 %)))
                            (range input-number))))
        :instruction-position (next-instruction-position computer)
        :input input
        :output output}
       )))))

(comment
  (def program [1002,4,3,4,33])
  (def instruction-position 0)
  (def input-number 2)
  (def mode [get (fn [x y] y) get])
  (nth mode 0)
  )

(defn answer [program instruction-position input output]
    (execute-instruction {:program program
                          :instruction-position instruction-position
                          :input input
                          :output output}))