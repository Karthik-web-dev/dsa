let SessionLoad = 1
let s:so_save = &g:so | let s:siso_save = &g:siso | setg so=0 siso=0 | setl so=-1 siso=-1
let v:this_session=expand("<sfile>:p")
silent only
silent tabonly
cd /mnt/d/Learning\ Curve/DSA/DSA-Java
if expand('%') == '' && !&modified && line('$') <= 1 && getline(1) == ''
  let s:wipebuf = bufnr('%')
endif
let s:shortmess_save = &shortmess
if &shortmess =~ 'A'
  set shortmess=aoOA
else
  set shortmess=aoO
endif
badd +10 input.txt
badd +0 output.txt
badd +29 src/tuf/step_4/binarySearch/bson1D/searchXinSorted.java
badd +0 term:///mnt/d/Learning\ Curve/DSA/DSA-Java//38395:/bin/fish
argglobal
%argdel
$argadd .
edit src/tuf/step_4/binarySearch/bson1D/searchXinSorted.java
let s:save_splitbelow = &splitbelow
let s:save_splitright = &splitright
set splitbelow splitright
wincmd _ | wincmd |
vsplit
wincmd _ | wincmd |
vsplit
2wincmd h
wincmd w
wincmd _ | wincmd |
split
1wincmd k
wincmd w
wincmd w
wincmd _ | wincmd |
split
1wincmd k
wincmd w
let &splitbelow = s:save_splitbelow
let &splitright = s:save_splitright
wincmd t
let s:save_winminheight = &winminheight
let s:save_winminwidth = &winminwidth
set winminheight=0
set winheight=1
set winminwidth=0
set winwidth=1
exe 'vert 1resize ' . ((&columns * 40 + 96) / 192)
exe '2resize ' . ((&lines * 45 + 25) / 50)
exe 'vert 2resize ' . ((&columns * 111 + 96) / 192)
exe '3resize ' . ((&lines * 1 + 25) / 50)
exe 'vert 3resize ' . ((&columns * 111 + 96) / 192)
exe '4resize ' . ((&lines * 23 + 25) / 50)
exe 'vert 4resize ' . ((&columns * 39 + 96) / 192)
exe '5resize ' . ((&lines * 23 + 25) / 50)
exe 'vert 5resize ' . ((&columns * 39 + 96) / 192)
argglobal
enew
file neo-tree\ filesystem\ \[1]
balt src/tuf/step_4/binarySearch/bson1D/searchXinSorted.java
setlocal foldmethod=manual
setlocal foldexpr=0
setlocal foldmarker={{{,}}}
setlocal foldignore=#
setlocal foldlevel=0
setlocal foldminlines=1
setlocal foldnestmax=20
setlocal foldenable
lcd /mnt/d/Learning\ Curve/DSA/DSA-Java
wincmd w
argglobal
setlocal foldmethod=manual
setlocal foldexpr=0
setlocal foldmarker={{{,}}}
setlocal foldignore=#
setlocal foldlevel=0
setlocal foldminlines=1
setlocal foldnestmax=20
setlocal foldenable
silent! normal! zE
let &fdl = &fdl
let s:l = 43 - ((22 * winheight(0) + 22) / 45)
if s:l < 1 | let s:l = 1 | endif
keepjumps exe s:l
normal! zt
keepjumps 43
normal! 029|
lcd /mnt/d/Learning\ Curve/DSA/DSA-Java
wincmd w
argglobal
if bufexists(fnamemodify("term:///mnt/d/Learning\ Curve/DSA/DSA-Java//38395:/bin/fish", ":p")) | buffer term:///mnt/d/Learning\ Curve/DSA/DSA-Java//38395:/bin/fish | else | edit term:///mnt/d/Learning\ Curve/DSA/DSA-Java//38395:/bin/fish | endif
if &buftype ==# 'terminal'
  silent file term:///mnt/d/Learning\ Curve/DSA/DSA-Java//38395:/bin/fish
endif
balt /mnt/d/Learning\ Curve/DSA/DSA-Java/src/tuf/step_4/binarySearch/bson1D/searchXinSorted.java
setlocal foldmethod=manual
setlocal foldexpr=0
setlocal foldmarker={{{,}}}
setlocal foldignore=#
setlocal foldlevel=0
setlocal foldminlines=1
setlocal foldnestmax=20
setlocal foldenable
let s:l = 42 - ((0 * winheight(0) + 0) / 1)
if s:l < 1 | let s:l = 1 | endif
keepjumps exe s:l
normal! zt
keepjumps 42
normal! 0
lcd /mnt/d/Learning\ Curve/DSA/DSA-Java
wincmd w
argglobal
if bufexists(fnamemodify("/mnt/d/Learning\ Curve/DSA/DSA-Java/input.txt", ":p")) | buffer /mnt/d/Learning\ Curve/DSA/DSA-Java/input.txt | else | edit /mnt/d/Learning\ Curve/DSA/DSA-Java/input.txt | endif
if &buftype ==# 'terminal'
  silent file /mnt/d/Learning\ Curve/DSA/DSA-Java/input.txt
endif
balt /mnt/d/Learning\ Curve/DSA/DSA-Java/src/tuf/step_4/binarySearch/bson1D/searchXinSorted.java
setlocal foldmethod=manual
setlocal foldexpr=0
setlocal foldmarker={{{,}}}
setlocal foldignore=#
setlocal foldlevel=0
setlocal foldminlines=1
setlocal foldnestmax=20
setlocal foldenable
silent! normal! zE
let &fdl = &fdl
let s:l = 10 - ((9 * winheight(0) + 11) / 23)
if s:l < 1 | let s:l = 1 | endif
keepjumps exe s:l
normal! zt
keepjumps 10
normal! 02|
lcd /mnt/d/Learning\ Curve/DSA/DSA-Java
wincmd w
argglobal
if bufexists(fnamemodify("/mnt/d/Learning\ Curve/DSA/DSA-Java/output.txt", ":p")) | buffer /mnt/d/Learning\ Curve/DSA/DSA-Java/output.txt | else | edit /mnt/d/Learning\ Curve/DSA/DSA-Java/output.txt | endif
if &buftype ==# 'terminal'
  silent file /mnt/d/Learning\ Curve/DSA/DSA-Java/output.txt
endif
balt /mnt/d/Learning\ Curve/DSA/DSA-Java/input.txt
setlocal foldmethod=manual
setlocal foldexpr=0
setlocal foldmarker={{{,}}}
setlocal foldignore=#
setlocal foldlevel=0
setlocal foldminlines=1
setlocal foldnestmax=20
setlocal foldenable
silent! normal! zE
let &fdl = &fdl
let s:l = 2 - ((1 * winheight(0) + 11) / 23)
if s:l < 1 | let s:l = 1 | endif
keepjumps exe s:l
normal! zt
keepjumps 2
normal! 0
lcd /mnt/d/Learning\ Curve/DSA/DSA-Java
wincmd w
2wincmd w
exe 'vert 1resize ' . ((&columns * 40 + 96) / 192)
exe '2resize ' . ((&lines * 45 + 25) / 50)
exe 'vert 2resize ' . ((&columns * 111 + 96) / 192)
exe '3resize ' . ((&lines * 1 + 25) / 50)
exe 'vert 3resize ' . ((&columns * 111 + 96) / 192)
exe '4resize ' . ((&lines * 23 + 25) / 50)
exe 'vert 4resize ' . ((&columns * 39 + 96) / 192)
exe '5resize ' . ((&lines * 23 + 25) / 50)
exe 'vert 5resize ' . ((&columns * 39 + 96) / 192)
tabnext 1
if exists('s:wipebuf') && len(win_findbuf(s:wipebuf)) == 0 && getbufvar(s:wipebuf, '&buftype') isnot# 'terminal'
  silent exe 'bwipe ' . s:wipebuf
endif
unlet! s:wipebuf
set winheight=1 winwidth=20
let &shortmess = s:shortmess_save
let &winminheight = s:save_winminheight
let &winminwidth = s:save_winminwidth
let s:sx = expand("<sfile>:p:r")."x.vim"
if filereadable(s:sx)
  exe "source " . fnameescape(s:sx)
endif
let &g:so = s:so_save | let &g:siso = s:siso_save
doautoall SessionLoadPost
unlet SessionLoad
" vim: set ft=vim :
