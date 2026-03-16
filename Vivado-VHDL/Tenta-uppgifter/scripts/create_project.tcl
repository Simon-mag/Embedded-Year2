# create_project.tcl (Vivado)
set script_dir [file dirname [file normalize [info script]]]
set proj_root  [file normalize "$script_dir/.."]
set proj_name  [file tail $proj_root]
set proj_dir   [file normalize "$proj_root/vivado"]

file mkdir $proj_dir
create_project $proj_name $proj_dir -part xc7s50csga324-1 -force
set_property target_language VHDL [current_project]

add_files -norecurse [glob "$proj_root/src/*.vhd"]
add_files -fileset constrs_1 -norecurse [glob "$proj_root/constraints/*.xdc"]
add_files -fileset sim_1 -norecurse [glob "$proj_root/tb/*.vhd"]

set_property top top [current_fileset]
set_property top tb_top [get_filesets sim_1]

update_compile_order -fileset sources_1
update_compile_order -fileset sim_1
