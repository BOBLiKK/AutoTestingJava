Domain testing table
| ID | Case / Domain                                | A(x1,y1) f(A) | B(x2,y2) f(B) | IntersectionType | Endpoint on line? | Perpendicular? | Why                                                 |
| -: | -------------------------------------------- | ------------: | ------------: | ---------------- | ----------------- | -------------- | --------------------------------------------------- |
| D1 | Infinite overlap (segment lies on line)      |       (1,1) 0 |       (6,4) 0 | INFINITE_POINTS  | yes               | n/a            | both endpoints on the same line                     |
| D2 | One point (endpoint touches line)            |       (1,1) 0 |       (3,3) 4 | ONE_POINT        | yes               | false          | one endpoint is on line                             |
| D3 | One point (crossing, boundary f=-1 and f=+1) |      (3,2) -1 |      (4,3) +1 | ONE_POINT        | no                | false          | endpoints are on different sides (closest boundary) |
| D4 | No intersection (same side, boundary f=-1)   |      (3,2) -1 |      (8,5) -1 | NO_INTERSECTION  | no                | false          | both endpoints on same side (boundary)              |
| D5 | Perpendicular + crossing (NOT at endpoint)   |      (4,3) +1 |    (7,-2) -33 | ONE_POINT        | no                | true           | slope is -5/3 (⊥ to 3/5) and signs differ           |
| D6 | Perpendicular + endpoint on line             |       (1,1) 0 |    (4,-4) -34 | ONE_POINT        | yes               | true           | endpoint on line + perpendicular direction          |
