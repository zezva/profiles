package com.example.feature_home.fragment

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.feature_home.databinding.FragmentHomeBinding
import com.example.feature_home.databinding.ItemHomeBinding
import com.example.feature_home.model.Gender
import com.example.feature_home.model.Profile
import com.example.feature_home.navigator.FeatureProfileNavigator
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var navigator: FeatureProfileNavigator


    private val profiles = listOf(
        Profile(
            username = "alice_wonder",
            email = "alice@example.com",
            age = 28,
            gender = Gender.FEMALE
        ),
        Profile(
            username = "bob_builder",
            email = "bob@example.com",
            age = 34,
            gender = Gender.MALE
        ),
        Profile(
            username = "charlie_rex",
            email = "charlie@example.com",
            age = 22,
            gender = Gender.MALE
        ),
        Profile(
            username = "diana_prince",
            email = "diana@example.com",
            age = 31,
            gender = Gender.FEMALE
        ),
        Profile(
            username = "morgan_lee",
            email = "morgan@example.com",
            age = 27,
            gender = Gender.OTHER
        ),
        Profile(
            username = "evan_stone",
            email = "evan@example.com",
            age = 45,
            gender = Gender.MALE
        ),
        Profile(
            username = "fiona_green",
            email = "fiona@example.com",
            age = 19,
            gender = Gender.FEMALE
        ),
        Profile(
            username = "alex_river",
            email = "alex@example.com",
            age = 38,
            gender = Gender.OTHER
        )
    )

    override fun onAttach(context: Context) {
        super.onAttach(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupHomeUI()
    }
    private fun setupHomeUI() {
        profiles.forEach { profile ->

            val itemHomeBinding =
                ItemHomeBinding.inflate(layoutInflater, binding.homeContainer, false)
            val username = profile.username
            val gender = profile.gender.name
            itemHomeBinding.username.text = username
            itemHomeBinding.gender.text = gender
            itemHomeBinding.root.setOnClickListener {
                navigator.navigateToProfile(profile)
            }
            binding.homeContainer.addView(itemHomeBinding.root)

        }
    }

}
